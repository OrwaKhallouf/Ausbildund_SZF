using FlexiDriveFuhrpark.Models.MyEnum;
using FlexiDriveFuhrpark.Models.AbstractAndInterface;
namespace FlexiDriveFuhrpark.Models.VehicleModels
{
    class Truck: Vehicle, IRentPrice
    {
        public double Capacity { get;}
        public int NumberOfAxles { get;}

        public Truck(string mark,
            VehicleType model,int manufactureYear,string licensePlate,double fuelCapacity,double capacity, int numberOfAxles) : base(mark, model, manufactureYear, licensePlate, fuelCapacity)
        {
            Capacity = capacity;
            NumberOfAxles = numberOfAxles;
        }
        public override string ToString()
        {
            return base.ToString() + "," + Capacity + "," + NumberOfAxles;
        }
        public double RentPriceCalculate(int day)
        {
            return (100 + Capacity * 0.8 + NumberOfAxles * 10) * day;
        }
    }
}
