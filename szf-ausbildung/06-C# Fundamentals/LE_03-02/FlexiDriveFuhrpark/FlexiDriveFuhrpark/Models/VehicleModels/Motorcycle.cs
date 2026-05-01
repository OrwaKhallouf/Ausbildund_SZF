using FlexiDriveFuhrpark.Models.MyEnum;
using FlexiDriveFuhrpark.Models.AbstractAndInterface;
namespace FlexiDriveFuhrpark.Models.VehicleModels
{
    internal class Motorcycle: Vehicle, IRentPrice
    {
        public MotorcycleType Type { get;}

        public Motorcycle(string mark,
            VehicleType model,
            int manufactureYear,
            string licensePlate,
            double fuelCapacity,
            MotorcycleType motorcycleType)
            : base(mark, model, manufactureYear, licensePlate, fuelCapacity)
        {
            Type = motorcycleType;
        }
        public override string ToString()
        {
            return base.ToString() + "," + Type;
        }
        public double RentPriceCalculate(int day)
        {
            return (30 + FuelCapacity * 2) * day;
        }
    }
}
