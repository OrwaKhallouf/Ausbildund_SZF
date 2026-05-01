using FlexiDriveFuhrpark.Models.MyEnum;
namespace FlexiDriveFuhrpark.Models.AbstractAndInterface

{
    abstract class Vehicle
    {
        public VehicleType Model { get; }
        public int ManufactureYear { get; }
        public double FuelCapacity { get; }
        public string Mark { get; }
        public string LicensePlate { get; }
        public Vehicle(string mark, VehicleType model, int manufactureYear, string licensePlate, double fuelCapacity)
        {
            Mark = mark;
            Model = model;
            ManufactureYear = manufactureYear;
            LicensePlate = licensePlate;
            FuelCapacity = fuelCapacity;
        }

        
        public override string ToString()
        {
            return Mark + "," + Model + "," + ManufactureYear + "," + LicensePlate + "," + FuelCapacity;
        }
    }
}
