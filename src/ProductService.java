import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class ProductService {
List<Product> products = new ArrayList<>();

    public void addProduct(Product p){
        products.add(p);
    }

    public List<Product> getAllProducts(){
        return products;
    }

    public Product getProduct(String name) {

        for(Product p : products){
            if(p.getName().equals(name))
                return p;
        }
        return null;
    }

    public List<Product> getProductWithText(String text) {
        String str = text.toLowerCase();
        List<Product> prods = new ArrayList<>();

        for(Product p : products){
            String name = p.getName().toLowerCase();
            String place = p.getPlace().toLowerCase();
            if(name.contains(text) || place.contains(text))
                prods.add(p);
        }

        return prods;
    }

    public List<Product> getProductByPlace (String text){
        String str = text.toLowerCase();
        List<Product> prods = new ArrayList<>();

        for(Product p : products){
            String place = p.getPlace().toLowerCase();

            if(place.equals(text)) prods.add(p);
        }
        return prods;
    }

    public List<Product> getProductOutOfWarranty (){
        int currentYear = Year.now().getValue();
        List<Product> prods = new ArrayList<>();
        for(Product p : products){
            int warranty = p.getWarranty();
            if(currentYear > warranty+1) prods.add(p);
        }
        return prods;
    }

}
