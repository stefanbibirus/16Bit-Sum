library IEEE;
use IEEE.STD_LOGIC_1164.ALL;

entity cla_4bit is
    port(
        A, B : in  std_logic_vector(3 downto 0);
        Cin  : in  std_logic;
        S    : out std_logic_vector(3 downto 0);
        Cout : out std_logic;
        P, G : out std_logic
    );
end cla_4bit;

architecture arch of cla_4bit is
    -- semnale interne pentru fiecare bit
    signal pi, gi : std_logic_vector(3 downto 0);
    signal c     : std_logic_vector(3 downto 0);
begin

    -- Carry Lookahead
    c(0) <= gi(0) or (pi(0) and Cin);
    c(1) <= gi(1) or (pi(1) and gi(0)) or (pi(1) and pi(0) and Cin);
    c(2) <= gi(2) or (pi(2) and gi(1)) or (pi(2) and pi(1) and gi(0))
          or (pi(2) and pi(1) and pi(0) and Cin);
    c(3) <= gi(3) or (pi(3) and gi(2)) or (pi(3) and pi(2) and gi(1))
          or (pi(3) and pi(2) and pi(1) and gi(0))
          or (pi(3) and pi(2) and pi(1) and pi(0) and Cin);

    -- 1-bit adders
    bit0: entity work.cla_1bit port map(A(0), B(0), Cin,  S(0), pi(0), gi(0));
    bit1: entity work.cla_1bit port map(A(1), B(1), c(0), S(1), pi(1), gi(1));
    bit2: entity work.cla_1bit port map(A(2), B(2), c(1), S(2), pi(2), gi(2));
    bit3: entity work.cla_1bit port map(A(3), B(3), c(2), S(3), pi(3), gi(3));

    -- output-uri globale
    P <= pi(3) and pi(2) and pi(1) and pi(0);
    G <= gi(3) or (pi(3) and gi(2)) or (pi(3) and pi(2) and gi(1))
          or (pi(3) and pi(2) and pi(1) and gi(0));

    Cout <= c(3);
end arch;
