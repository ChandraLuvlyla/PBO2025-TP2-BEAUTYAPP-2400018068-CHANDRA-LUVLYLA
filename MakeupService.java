public class MakeupService extends AbstractService {
    public MakeupService(String name, double price) {
        super(name, price);
    }

    @Override
    public String getDescription() {
        return "Makeup: " + super.getDescription();
    }
}