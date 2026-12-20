import React, { useEffect, useState } from "react";

import { searchProducts } from "../services/productService";

function ProductSearch() {

    const [search, setSearch] = useState("");
    const [category, setCategory] = useState("");

    const [page, setPage] = useState(0);
    const [size] = useState(10);

    const [products, setProducts] = useState([]);

    const [total, setTotal] = useState(0);
    const [totalPages, setTotalPages] = useState(0);

    const [loading, setLoading] = useState(false);
    const [error, setError] = useState("");

    useEffect(() => {

        const controller = new AbortController();

        const timer = setTimeout(async () => {

            setLoading(true);
            setError("");

            try {

                const data = await searchProducts({
                    q: search,
                    category,
                    page,
                    size,
                    signal: controller.signal
                });

                if (!controller.signal.aborted) {

                    setProducts(data.items);
                    setTotal(data.total);
                    setTotalPages(data.totalPages);

                }

            } catch (err) {

                if (
                    !controller.signal.aborted &&
                    err.name !== "AbortError"
                ) {

                    setError(
                        "Unable to fetch products. Please try again."
                    );

                    setProducts([]);
                    setTotal(0);
                    setTotalPages(0);
                }

            } finally {

                if (!controller.signal.aborted) {
                    setLoading(false);
                }
            }

        }, 300);

        return () => {
            clearTimeout(timer);
            controller.abort();
        };

    }, [search, category, page, size]);

    const handleSearch = (value) => {
        setSearch(value);
        setPage(0);
    };

    const handleCategory = (value) => {
        setCategory(value);
        setPage(0);
    };

    return (

        <div className="container py-5">

            <h2 className="mb-4">
                Product Search
            </h2>

            {/* Search and Category */}

            <div className="row mb-4">

                <div className="col-md-8 mb-3">

                    <label
                        htmlFor="search"
                        className="form-label"
                    >
                        Product Name
                    </label>

                    <input
                        id="search"
                        type="text"
                        className="form-control"
                        placeholder="Search products..."
                        value={search}
                        onChange={(event) =>
                            handleSearch(event.target.value)
                        }
                    />

                </div>

                <div className="col-md-4 mb-3">

                    <label
                        htmlFor="category"
                        className="form-label"
                    >
                        Category
                    </label>

                    <select
                        id="category"
                        className="form-select"
                        value={category}
                        onChange={(event) =>
                            handleCategory(event.target.value)
                        }
                    >

                        <option value="">
                            All Categories
                        </option>

                        <option value="TOOLS">
                            TOOLS
                        </option>

                        <option value="OFFICE">
                            OFFICE
                        </option>

                        <option value="ELECTRONICS">
                            ELECTRONICS
                        </option>

                    </select>

                </div>

            </div>

            {/* Total Count */}

            <p>
                Total Products: {total}
            </p>

            {/* Loading */}

            {loading && (
                <p role="status">
                    Loading products...
                </p>
            )}

            {/* Error */}

            {error && (
                <div
                    className="alert alert-danger"
                    role="alert"
                >
                    {error}
                </div>
            )}

            {/* No Results */}

            {!loading &&
                !error &&
                products.length === 0 && (

                    <div className="alert alert-info">
                        No products found.
                    </div>

                )}

            {/* Product Table */}

            {!loading &&
                !error &&
                products.length > 0 && (

                    <div className="table-responsive">

                        <table className="table table-bordered table-hover">

                            <thead className="table-light">

                                <tr>
                                    <th>Product ID</th>
                                    <th>Product Name</th>
                                    <th>Category</th>
                                    <th>Price</th>
                                </tr>

                            </thead>

                            <tbody>

                                {products.map((product) => (

                                    <tr key={product.id}>

                                        <td>
                                            {product.id}
                                        </td>

                                        <td>
                                            {product.name}
                                        </td>

                                        <td>
                                            {product.category}
                                        </td>

                                        <td>
                                            ${(product.priceCents / 100).toFixed(2)}
                                        </td>

                                    </tr>

                                ))}

                            </tbody>

                        </table>

                    </div>

                )}

            {/* Pagination */}

            <div className="d-flex align-items-center gap-3 mt-4">

                <button
                    className="btn btn-outline-primary"
                    disabled={page === 0 || loading}
                    onClick={() => setPage(page - 1)}
                >
                    Previous
                </button>

                <span>
                    Page {page + 1} of {totalPages}
                </span>

                <button
                    className="btn btn-outline-primary"
                    disabled={
                        page + 1 >= totalPages || loading
                    }
                    onClick={() => setPage(page + 1)}
                >
                    Next
                </button>

            </div>

        </div>
    );
}

export default ProductSearch;