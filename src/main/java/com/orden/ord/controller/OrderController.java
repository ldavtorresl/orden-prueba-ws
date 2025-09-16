package com.orden.ord.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.orden.ord.dto.OrderDto;
import com.orden.ord.emnums.EstatusOrder;
import com.orden.ord.service.OrderService;
import com.orden.ord.util.ResponseFormat;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/")
public class OrderController {
	@Autowired
	private OrderService orderService;
	
	@GetMapping
	public ResponseEntity<Map<String, Object>> main() {
		System.out.println("test");
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@PostMapping("createOrder")
	@Operation(summary = "Create Order")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Create order: List<ProductDto.class>", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = OrderDto.class)) }),
			@ApiResponse(responseCode = "400", description = "The order cannot be created") })
	public ResponseEntity<Map<String, Object>> createOrder(
			@RequestHeader(name = "Authorization") String Authorization, @RequestBody OrderDto orderDto) {
		try {
			return ResponseFormat.successEntity(orderService.addOrder(orderDto));
		} catch (Exception e) {
			return ResponseFormat.errorEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("getOrderById/{orderId}")
	@Operation(summary = "Get order by id order")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = " List<OrderDto.class>"),
			@ApiResponse(responseCode = "400", description = "The order cannot be find it") })
	public ResponseEntity<Map<String, Object>> getOrderById(
			@RequestHeader(name = "Authorization") String Authorization, @PathVariable Long orderId) {
		try {
			return ResponseFormat.successEntity(orderService.getOrderById(orderId));
		} catch (Exception e) {
			return ResponseFormat.errorEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}
	
	@PutMapping("changeOrderStatus/{orderId}")
	@Operation(summary = "Change order status")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "200", description = "Order status updated successfully", 
	        content = {
	            @Content(mediaType = "application/json", schema = @Schema(implementation = String.class))
	        }),
	    @ApiResponse(responseCode = "400", description = "The order status cannot be updated")
	})
	public ResponseEntity<Map<String, Object>> changeOrderStatus(
	        @RequestHeader(name = "Authorization") String Authorization,
	        @PathVariable Long orderId,
	        @RequestParam EstatusOrder status) {
	    try {
	        String result = orderService.changeStatusOrder(orderId, status);
	        return ResponseFormat.successEntity(result);
	    } catch (Exception e) {
	        return ResponseFormat.errorEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
	    }
	}
}
