# simple dictionary attack on the md5 hashes dumped from dvwa
import hashlib

hashes = {
    "admin": "5f4dcc3b5aa765d61d8327deb882cf99",
    "gordonb": "e99a18c428cb38d5f260853678922e03",
    "1337": "8d3533d75ae2c3966d7e0d4fcc69216b",
    "pablo": "0d107d09f5bbe40cade3de5c71e9e9b7",
    "smithy": "5f4dcc3b5aa765d61d8327deb882cf99",
}

# small list of very common passwords
words = ["123456", "password", "12345678", "qwerty", "abc123", "111111", "letmein",
         "monkey", "dragon", "admin", "welcome", "charley", "football", "iloveyou",
         "sunshine", "master", "shadow", "pakistan", "lahore", "secret"]

for user, h in hashes.items():
    found = None
    for w in words:
        if hashlib.md5(w.encode()).hexdigest() == h:
            found = w
            break
    if found:
        print(user.ljust(8), h, "->", found)
    else:
        print(user.ljust(8), h, "-> not found")
