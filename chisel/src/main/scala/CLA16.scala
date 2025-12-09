import chisel3._

class CLA16 extends Module {
  val io = IO(new Bundle {
    val A    = Input(UInt(16.W))
    val B    = Input(UInt(16.W))
    val Cin  = Input(Bool())
    val S    = Output(UInt(16.W))
    val Cout = Output(Bool())
  })

  val blocks = (0 until 4).map(_ => Module(new CLA4))

  val P = Wire(Vec(4, Bool()))
  val G = Wire(Vec(4, Bool()))
  val Cblk = Wire(Vec(4, Bool()))
  val Sblk = Wire(Vec(4, UInt(4.W)))  // store each 4-bit sum

  // connect inputs and get P, G from each block
  for (i <- 0 until 4) {
    val lo = i * 4
    val hi = lo + 3

    blocks(i).io.A := io.A(hi, lo)
    blocks(i).io.B := io.B(hi, lo)
    P(i) := blocks(i).io.P
    G(i) := blocks(i).io.G
  }

  // compute higher level carry lookahead
  Cblk(0) := G(0) || (P(0) && io.Cin)
  Cblk(1) := G(1) || (P(1) && G(0)) || (P(1) && P(0) && io.Cin)
  Cblk(2) := G(2) || (P(2) && G(1)) || (P(2) && P(1) && G(0)) ||
             (P(2) && P(1) && P(0) && io.Cin)
  Cblk(3) := G(3) || (P(3) && G(2)) || (P(3) && P(2) && G(1)) ||
             (P(3) && P(2) && P(1) && G(0)) ||
             (P(3) && P(2) && P(1) && P(0) && io.Cin)

  // connect carries and collect sums
  for (i <- 0 until 4) {
    if (i == 0) {
      blocks(i).io.Cin := io.Cin
    } else {
      blocks(i).io.Cin := Cblk(i - 1)
    }
    Sblk(i) := blocks(i).io.S
  }

  // concatenate all 4-bit sums into 16-bit output
  io.S := Sblk.asUInt
  io.Cout := Cblk(3)
}