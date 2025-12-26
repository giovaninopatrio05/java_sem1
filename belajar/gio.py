import matplotlib.pyplot as plt

x = [2019, 2020, 2021, 2022, 2023, 2024, 2025]
y = [120, 230, 300, 390, 470, 500, 300]

plt.plot(x, y, marker="o", color="red", linestyle="dashed")
plt.title("TOKO BAJU ONLINE")
plt.xlabel("Tahun")
plt.ylabel("pendapatan (dalam juta rupiah)")
plt.grid(True)
plt.show()