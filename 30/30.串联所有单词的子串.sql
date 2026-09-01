DECLARE @s VARCHAR(MAX) = 'barfoothefoobarman';
DECLARE @word_len INT = 3;
DECLARE @word_cnt INT = 2;
DECLARE @total_len INT = @word_len * @word_cnt;
DECLARE @s_len INT = LEN(@s);

WITH nums AS (
    SELECT n = 0
    UNION ALL
    SELECT n + 1 FROM nums WHERE n < 1000
),
starts AS (
    SELECT pos = n
    FROM nums
    WHERE n + @total_len <= @s_len
),
[offsets] AS (
    SELECT [off] = 0 UNION ALL SELECT 1
),
split AS (
    SELECT
        pos,
        word = SUBSTRING(@s, pos + 1 + [off] * @word_len, @word_len)
    FROM starts
    CROSS JOIN [offsets]
),
win_cnt AS (
    SELECT pos, word, cnt = COUNT(*)
    FROM split
    GROUP BY pos, word
),
target AS (
    SELECT word = 'foo', cnt = 1
    UNION ALL
    SELECT word = 'bar', cnt = 1
)
SELECT DISTINCT m.pos AS answer
FROM win_cnt m
INNER JOIN target t
    ON m.word = t.word AND m.cnt = t.cnt
GROUP BY m.pos
HAVING COUNT(*) = @word_cnt
ORDER BY answer
OPTION (MAXRECURSION 1000);