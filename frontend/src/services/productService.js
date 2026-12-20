const API_URL = "http://localhost:8080/api/products/search";

export const searchProducts = async ({
    q = "",
    category = "",
    page = 0,
    size = 10,
    signal
}) => {

    const params = new URLSearchParams();

    params.append("q", q);
    params.append("page", page);
    params.append("size", size);

    if (category) {
        params.append("category", category);
    }

    const response = await fetch(
        `${API_URL}?${params.toString()}`,
        {
            method: "GET",
            signal
        }
    );

    if (!response.ok) {
        throw new Error(
            `Search failed with status ${response.status}`
        );
    }

    return response.json();
};