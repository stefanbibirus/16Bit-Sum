import chisel3._
import chisel3.util.Cat

class CLA4 extends Module {
  val io = IO(new Bundle {
    val A    = Input(UInt(4.W))
    val B    = Input(UInt(4.W))
    val Cin  = Input(Bool())
    val S    = Output(UInt(4.W))
    val Cout = Output(Bool())
    val P    = Output(Bool())
    val G    = Output(Bool())
  })

  val bitAdders = (0 until 4).map(_ => Module(new CLA1Bit))
  val p = Wire(Vec(4, Bool()))
  val g = Wire(Vec(4, Bool()))
  val c = Wire(Vec(4, Bool()))
  val s = Wire(Vec(4, Bool()))  // temporary wire for sum bits

  // connect inputs and get p, g from each 1-bit adder
  for (i <- 0 until 4) {
    bitAdders(i).io.a := io.A(i)
    bitAdders(i).io.b := io.B(i)
    p(i) := bitAdders(i).io.p
    g(i) := bitAdders(i).io.g
  }

  // compute carry lookahead (p and g are now defined!)
  c(0) := g(0) || (p(0) && io.Cin)
  c(1) := g(1) || (p(1) && g(0)) || (p(1) && p(0) && io.Cin)
  c(2) := g(2) || (p(2) && g(1)) || (p(2) && p(1) && g(0)) ||
          (p(2) && p(1) && p(0) && io.Cin)
  c(3) := g(3) || (p(3) && g(2)) || (p(3) && p(2) && g(1)) ||
          (p(3) && p(2) && p(1) && g(0)) ||
          (p(3) && p(2) && p(1) && p(0) && io.Cin)

  // connect carries to adders and get sums
  for (i <- 0 until 4) {
    if (i == 0) {
      bitAdders(i).io.cin := io.Cin
    } else {
      bitAdders(i).io.cin := c(i - 1)
    }
    s(i) := bitAdders(i).io.s
  }

  // convert Vec to UInt for output
  io.S := s.asUInt
  io.Cout := c(3)
  io.P := p.reduce(_ && _)
  io.G := g(3) ||
          (p(3) && g(2)) ||
          (p(3) && p(2) && g(1)) ||
          (p(3) && p(2) && p(1) && g(0))
}