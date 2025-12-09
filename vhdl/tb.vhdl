library IEEE;
use IEEE.STD_LOGIC_1164.ALL;

entity tb is end tb;

architecture sim of tb is
    signal A, B : std_logic_vector(15 downto 0);
    signal Cin  : std_logic := '0';
    signal S    : std_logic_vector(15 downto 0);
    signal Cout : std_logic;
begin
    uut: entity work.cla_16bit
        port map(A => A, B => B, Cin => Cin, S => S, Cout => Cout);

    process
    begin
        A <= x"0001"; B <= x"0001"; wait for 10 ns;
        A <= x"00FF"; B <= x"0001"; wait for 10 ns;
        A <= x"1234"; B <= x"5678"; wait for 10 ns;
        A <= x"FFFF"; B <= x"0001"; wait for 10 ns;
        wait;
    end process;

end sim;
