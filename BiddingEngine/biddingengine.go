package main

import "github.com/gin-gonic/gin"

func main() {
	// 1. Create a new Gin router with default middleware
	router := gin.Default()

	// 2. Define a simple GET endpoint at /ping
	router.GET("/ping", func(c *gin.Context) {
		// 3. Respond with a JSON message
		c.JSON(200, gin.H{
			"message": "pong",
		})
	})

	// 4. Start the server on port 8083
	// We'll use a different port to avoid conflicts
	router.Run(":8083")
}
