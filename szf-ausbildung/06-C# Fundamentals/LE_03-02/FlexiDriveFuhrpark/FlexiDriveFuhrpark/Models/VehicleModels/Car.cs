using FlexiDriveFuhrpark.Models.MyEnum;
using FlexiDriveFuhrpark.Models.AbstractAndInterface;
namespace FlexiDriveFuhrpark.Models.VehicleModels
{
    class Car: Vehicle, IRentPrice
    {
        public int NumberOfSeats { get; }
        public CarType Type { get; }

        public Car(string mark,
            VehicleType model, 
            int manufactureYear,
            string licensePlate,
            double fuelCapacity, 
            int numberOfSeats,
            CarType carType)
            : base(mark, model, manufactureYear, licensePlate, fuelCapacity)
        {
            NumberOfSeats = numberOfSeats;
            Type = carType;
        }
        public override string ToString()
        {
            return base.ToString() + "," + NumberOfSeats + ","+ Type;
        }
        public double RentPriceCalculate(int day)
        {
            return (50 + NumberOfSeats * 5 + FuelCapacity * 1.5) * day;
        }
    }
}
