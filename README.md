````markdown
# CLA16 Chisel & VHDL

---

## 1. Cerinte de sistem

### Chisel (Scala)

- Java JDK 17+ sau 21
- SBT 1.8+
- Scala 2.13
- Linux / macOS / WSL

Instalare SBT (Ubuntu):

```bash
sudo apt update
sudo apt install openjdk-21-jdk sbt
````

### VHDL

* GHDL (compilare si simulare)
* GTKWave (vizualizare semnale)

Instalare (Ubuntu):

```bash
sudo apt install ghdl gtkwave
```

---

## 2. Structura proiect

```
chisel/
├── build.sbt
├── project/plugins.sbt
├── src/main/scala/
│   ├── CLA1Bit.scala
│   ├── CLA4.scala
│   └── CLA16.scala
└── src/test/scala/CLA16Test.scala

vhdl/
├── cla_1bit.vhdl
├── cla_4bit.vhdl
├── cla_16bit.vhdl
└── tb.vhdl

scripts/
├── run_chisel.sh
└── run_vhdl.sh
```

---

## 3. Chisel - compilare si testare

Rulare test:

```bash
sbt clean test
```

* Testele sunt in `src/test/scala/CLA16Test.scala`
* Simuleaza mai multe cazuri de adunare pentru CLA16

Generare VCD pentru GTKWave (optional):

```scala
test(new CLA16) { c =>
  c.io.A.poke(1.U)
  c.io.B.poke(1.U)
  c.io.Cin.poke(false.B)
  c.clock.step(1)
  c.io.S.expect(2.U)
}
```

---

## 4. VHDL - simulare

Compilare:

```bash
ghdl -a vhdl/cla_1bit.vhdl
ghdl -a vhdl/cla_4bit.vhdl
ghdl -a vhdl/cla_16bit.vhdl
ghdl -a vhdl/tb.vhdl
```

Elaborare si rulare testbench:

```bash
ghdl -e tb
ghdl -r tb --vcd=wave.vcd --stop-time=50ns
```

Vizualizare in GTKWave:

```bash
gtkwave wave.vcd
```

* Navigheaza semnalele `A`, `B`, `Cin`, `S`, `Cout`.

```
```
