books = []

n = int(input("Nhập số lượng sách: "))

for i in range(n):
    print(f"\nNhập thông tin sách {i+1}:")
    ten = input("Ten Sach: ")
    tac_gia = input("T: ")
    nam = input("nam: ")
    books.append({"Tên": ten, "Tác giả": tac_gia, "Năm": nam})

for b in books:
    print(f"- {b['Tên']} | {b['Tác giả']} | {b['Năm']}")
