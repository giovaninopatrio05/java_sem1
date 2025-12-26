bintang = 9
batang = 3

for i in range(bintang):
    spasi = " " * (bintang - i)
    bin = "*" * (2 * i + 1)
    print(spasi +bin)

for j in range(batang):
    spasi = " " * (bintang - 1)
    bat = "|" * 2
    print(spasi + bat)