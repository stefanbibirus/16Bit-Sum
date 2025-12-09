import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec

class CLA16Test extends AnyFlatSpec with ChiselScalatestTester {
  "CLA16" should "correctly add numbers" in {
    test(new CLA16) { c =>
      val tests = Seq(
        (0x0001, 0x0001, false, 0x0002, false),
        (0x00FF, 0x0001, false, 0x0100, false),
        (0x1234, 0x5678, false, 0x68AC, false),
        (0xFFFF, 0x0001, false, 0x0000, true)
      )
      
      println("\n" + "="*60)
      println("CLA16 Test Results")
      println("="*60)
      
      for ((a, b, cin, expectedS, expectedCout) <- tests) {
        c.io.A.poke(a.U)
        c.io.B.poke(b.U)
        c.io.Cin.poke(cin.B)
        c.clock.step(1)
        
        val actualS = c.io.S.peek().litValue
        val actualCout = c.io.Cout.peek().litValue
        val cinInt = if (cin) 1 else 0
        
        println(f"  0x$a%04X + 0x$b%04X + $cinInt%d = 0x$actualS%04X (Cout: $actualCout)")
        
        c.io.S.expect(expectedS.U)
        c.io.Cout.expect(expectedCout.B)
      }
      
      println("="*60)
      println("All tests passed!")
      println("="*60 + "\n")
    }
  }
}