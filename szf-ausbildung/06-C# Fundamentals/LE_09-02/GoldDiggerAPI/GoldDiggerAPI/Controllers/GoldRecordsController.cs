using Microsoft.AspNetCore.Mvc;
using GoldDiggerAPI.Models;
using GoldDiggerAPI.Services;

namespace GoldDiggerAPI.Controllers
{
    [ApiController]
    [Route("api/[controller]")]
    public class GoldRecordsController : ControllerBase
    {
        private readonly IGoldRecordsRepository _repository;
        public GoldRecordsController(IGoldRecordsRepository repository)
        {
            _repository = repository;
        }
        [HttpGet]
        public async Task<IActionResult> GetAll()
        {
            try
            {
                var records = await _repository.GetAllGoldRecord();
                return Ok(records);
            }
            catch(Exception ex)
            {
                return StatusCode(500,ex.Message);
            }
        }
        [HttpGet("{id}")]
        public async Task<IActionResult> Get(int id)
        {
            try
            {
                var record = await _repository.GetById(id);
                if(record == null)
                {
                    return NotFound($"Record with Id {id} not found");
                }
                return Ok(record);
            }
            catch (Exception ex)
            {
                return StatusCode(500,ex.Message);
            }

        }
        [HttpPost]
        public async Task<IActionResult> Create([FromBody] GoldRecord record)
        {
            try
            {
                if (record == null) return BadRequest("Record should not be empty");
                if (string.IsNullOrWhiteSpace(record.Location)) return BadRequest("Location should not be empty");
                if(record.Amount <= 0) return BadRequest("Amount must be positive number");
                record.CreatedOn = DateTime.Now;
                var recordId = await _repository.CreateNewRecord(record);
                record.Id = recordId;
                return Ok(record);
            }
            catch (Exception ex)
            {
                return StatusCode(500, ex.Message);
            }
        }
        [HttpPut("{id}")]
        public async Task<IActionResult> Update(int id, [FromBody] GoldRecord record)
        {
            try
            {
                if(id != record.Id) return BadRequest("Id not match");
                if (string.IsNullOrWhiteSpace(record.Location)) return BadRequest("Location should not be empty");
                if (record.Amount <= 0) return BadRequest("Amount must be positive number");
                var exists = await _repository.GetById(id);
                if (exists == null) return NotFound("Not found");
                await _repository.UpdateRecord(id, record);
                return NoContent();
            }
            catch (Exception ex)
            {
                return StatusCode(500, ex.Message);
            }
        }
        [HttpDelete("{id}")]
        public async Task<IActionResult> Delete(int id)
        {
            var exists = await _repository.GetById(id);
            if (exists == null) return NotFound("not found");
            await _repository.DeleteRecord(id);
            return NoContent();
        }
    }
}
