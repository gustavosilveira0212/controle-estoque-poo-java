package applications;

import java.util.Scanner;

import logicProduct.Product;

public class Program {
	public static void main(String[] args) {
		
		Scanner leitor = new Scanner(System.in);
		
		Product product;
		
		product = new Product();
		
		char addProduct = 'Y';
		char removeProduct = 'Y';
		
		System.out.print("Enter the product name: ");
		product.name = leitor.next();
		
		System.out.print("Enter the product price: $ ");
		product.price = leitor.nextDouble();
		
		System.out.print("Enter the quantity of the product: ");
		product.quantity = leitor.nextInt();
		
		double valueT = product.TotalValueInStock();
		
		System.out.printf("Product data: %s, $ %.2f, %d units%nTotal: %.2f%n", product.name.toUpperCase(), product.price, product.quantity, valueT);
		
		System.out.print("Do you want to add any other products? Y/N ");
		addProduct = leitor.next().charAt(0);
		
		while (addProduct == 'Y' || addProduct == 'y') {
			System.out.print("Enter the number of products to be add in stock: ");
			int qty = leitor.nextInt();
			product.AddProduct(qty);
			
			double totalAdd = product.TotalValueInStock();
			
			  System.out.printf(
				        "Updated data: %s, $ %.2f, %d units%nTotal: %.2f%n",
				        product.name.toUpperCase(),
				        product.price,
				        product.quantity,
				        totalAdd);
			  
			  System.out.print("Do you want to add more products? Y/N ");
			  addProduct = leitor.next().charAt(0);
			  
		}
		
		System.out.print("Do you want to remove any other products? Y/N ");
		removeProduct = leitor.next().charAt(0);
		
		while (removeProduct == 'Y' || removeProduct == 'y') {
			System.out.print("Enter the number of products to be remove in stock: ");
			int qtyR = leitor.nextInt();
			product.RemoveProduct(qtyR);
			
			double totalRemove = product.TotalValueInStock();
			
			System.out.printf("Updated data: %s, $ %.2f, %d units%nTotal: %.2f%n",
					product.name.toUpperCase(),
					product.price,
					product.quantity, 
					totalRemove);
			
			System.out.print("Do you want to remove more products? Y/N ");
			removeProduct = leitor.next().charAt(0);
			
		}
		
		leitor.close();
	}
}