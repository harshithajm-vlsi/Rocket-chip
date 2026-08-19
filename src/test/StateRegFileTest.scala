# StateRegFile Reset Test

```scala
package gcd

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec

class StateRegFileTest extends AnyFlatSpec with ChiselScalatestTester {

  "StateRegFile" should "reset all registers to zero" in {
    test(new StateRegFile) { c =>

      // Check x0-x4 after reset
      for (i <- 0 until 5) {
        c.io.rdAddr.poke(i.U)
        c.clock.step()
        c.io.rdData.expect(0.U)
      }

    }
  }
}
```
