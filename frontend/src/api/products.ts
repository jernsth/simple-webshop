// src/api/products.js

export async function fetchProducts() {
  const res = await fetch("/api/products");
  if (!res.ok) {
    throw new Error("Fehler beim Laden der Produkte");
  }
  return await res.json();
}
