public class WardrobeService extends AbstractService {
    public WardrobeService(String name, double price) {
        super(name, price);
    }

    @Override
    public String getDescription() {
        return "Wardrobe: " + super.getDescription();
    }
}