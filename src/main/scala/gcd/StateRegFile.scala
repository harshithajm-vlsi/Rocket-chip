package gcd

import chisel3._

class StateRegFile extends Module {
  val io = IO(new Bundle {
    val wrEn   = Input(Bool())
    val wrAddr = Input(UInt(3.W))
    val wrData = Input(UInt(64.W))

    val rdAddr = Input(UInt(3.W))
    val rdData = Output(UInt(64.W))
  })

  val regs = RegInit(VecInit(Seq.fill(5)(0.U(64.W))))

  when(io.wrEn && io.wrAddr < 5.U) {
    regs(io.wrAddr) := io.wrData
  }

  io.rdData := Mux(io.rdAddr < 5.U, regs(io.rdAddr), 0.U)
}