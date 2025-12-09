library IEEE;
use IEEE.STD_LOGIC_1164.ALL;

entity cla_1bit is
    port(
        a, b, cin : in  std_logic;
        s, p, g   : out std_logic
    );
end cla_1bit;

architecture behav of cla_1bit is
    signal pi, gi : std_logic;  -- semnale interne pentru p și g
begin
    pi <= a xor b;
    gi <= a and b;
    s <= pi xor cin;

    -- atribui output-urile
    p <= pi;
    g <= gi;
end behav;
