- **Name:** Nattamate Chaibanjongwat
- **Student ID:** 693040432-2
- **Section:** 2


## Questions


1. What are the two ways the guessing loop in NumberGuessingGame can end, and how does your loop condition check both?
ตอบ ลูปที่ 1 สามารถจบได้เมื่อผู้เล่นตอบครบจำนวนครั้งที่สามารถทายได้แล้ว ลูปที่ 2 จบได้ด้วยการพิมตัวอักษรตัวอื่นที่ไม่ใช่ y หรือ Y เป็นการจบเกม
2. Which loop did you use to keep asking for the max value in ConfigurableNumberGuessingGame, and why does it fit a value that must be read before it can be checked?
ตอบ ใช้ while เพราะ while จะทำซ้ำเรื่อยๆเมื่อเข้าเงื่อนไข 
3. In NumberGuessingGames, why must the answer be generated inside the loop that repeats the games? What would the player notice if it were generated only once?
ตอบ เพราะว่าโค้ดที่ใช้สุ่มเลขอยุ่ใน do-while พอวนซ้ำใหม่ก็สุ่มตัวเลขใหม่ทุกครั้ง ถ้าคำตอบเหมือนเดิมทุกรอบผู้เล่นจะรู้คำตอบของรอบต่อๆไปทำให้เล่นไม่สนุก
