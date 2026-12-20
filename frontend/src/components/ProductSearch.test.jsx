import { render, screen, waitFor } from "@testing-library/react";


import { searchProducts } from "../services/productService";
import ProductSearch from "./ProductSearch";

jest.mock("../services/productService", () => ({
    searchProducts: jest.fn()
}));

describe("ProductSearch", () => {

    beforeEach(() => {
        jest.clearAllMocks();
    });

    test("should display products from API", async () => {

        searchProducts.mockResolvedValue({
            items: [
                {
                    id: "FIX-001",
                    name: "Alpha Drill",
                    category: "TOOLS",
                    priceCents: 10000
                }
            ],
            page: 0,
            size: 10,
            total: 1,
            totalPages: 1
        });

        render(<ProductSearch/>);

        expect(
            await screen.findByText("Alpha Drill")
        ).toBeInTheDocument();

        expect(
            screen.getByText("$100.00")
        ).toBeInTheDocument();

    });

    test("should display error when API fails", async () => {

        searchProducts.mockRejectedValue(
            new Error("API failed")
        );

        render(<ProductSearch />);

        await waitFor(() => {

            expect(
                screen.getByRole("alert")
            ).toBeInTheDocument();

        });

    });

});