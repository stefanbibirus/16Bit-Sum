library IEEE;
use IEEE.STD_LOGIC_1164.ALL;

entity cla_16bit is
    port(
        A, B : in  std_logic_vector(15 downto 0);
        Cin  : in  std_logic;
        S    : out std_logic_vector(15 downto 0);
        Cout : out std_logic
    );
end cla_16bit;

architecture arch of cla_16bit is
    signal P, G : std_logic_vector(3 downto 0);
    signal Cblk : std_logic_vector(3 downto 0);
begin
    -- higher-level carry lookahead
    Cblk(0) <= G(0) or (P(0) and Cin);
    Cblk(1) <= G(1) or (P(1) and G(0)) or (P(1) and P(0) and Cin);
    Cblk(2) <= G(2) or (P(2) and G(1)) or (P(2) and P(1) and G(0))
             or (P(2) and P(1) and P(0) and Cin);
    Cblk(3) <= G(3) or (P(3) and G(2)) or (P(3) and P(2) and G(1))
             or (P(3) and P(2) and P(1) and G(0))
             or (P(3) and P(2) and P(1) and P(0) and Cin);

    -- blocurile de 4 biti
    blk0: entity work.cla_4bit port map(
        A(3 downto 0), B(3 downto 0), Cin, S(3 downto 0), open, P(0), G(0)
    );
    blk1: entity work.cla_4bit port map(
        A(7 downto 4), B(7 downto 4), Cblk(0), S(7 downto 4), open, P(1), G(1)
    );
    blk2: entity work.cla_4bit port map(
        A(11 downto 8), B(11 downto 8), Cblk(1), S(11 downto 8), open, P(2), G(2)
    );
    blk3: entity work.cla_4bit port map(
        A(15 downto 12), B(15 downto 12), Cblk(2), S(15 downto 12), Cout, P(3), G(3)
    );
end arch;
