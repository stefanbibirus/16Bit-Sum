import chisel3._

class CLA1Bit extends Module {
  val io = IO(new Bundle {
    val a   = Input(Bool())
    val b   = Input(Bool())
    val cin = Input(Bool())
    val s   = Output(Bool())
    val p   = Output(Bool())
    val g   = Output(Bool())
  })

  io.p := io.a ^ io.b
  io.g := io.a & io.b
  io.s := io.p ^ io.cin
}
