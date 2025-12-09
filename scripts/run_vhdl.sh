#!/bin/bash
cd ../vhdl

ghdl -a cla_1bit.vhdl
ghdl -a cla_4bit.vhdl
ghdl -a cla_16bit.vhdl
ghdl -a tb.vhdl

ghdl -e tb
ghdl -r tb --vcd=wave.vcd

gtkwave wave.vcd &
