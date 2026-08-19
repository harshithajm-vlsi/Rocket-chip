import chisel3._

class StateReg extends Module {
  val io = IO(new Bundle {
    val in = Input(UInt(64.W))
    val out = Output(UInt(64.W))
  })

  val reg = RegInit(0.U(64.W))

  reg := io.in
  io.out := reg
}