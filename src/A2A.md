# Multi-Agent System Design: Personalized Information Assistant

## 1. Introduction

This document outlines the design and requirements for a "Personalized Information Assistant" multi-agent system. The system's primary goal is to provide users with a unified and intelligent interface to access various types of information and services by orchestrating specialized AI agents. The **Host (Multi-Agent) Agent** serves as the central entry point and orchestrator for all user interactions.

## 2. System Goals

* Provide a single, intuitive interface for diverse information queries.
* Enable intelligent decomposition and delegation of complex user requests to specialized agents.
* Allow for seamless integration of new capabilities by adding new specialized agents.
* Support hierarchical delegation, where specialized agents can, in turn, call other specialized agents.
* Ensure efficient and coherent aggregation of results from multiple agents.

## 3. Architecture Overview

The system follows a distributed multi-agent architecture built upon the Agent2Agent (A2A) protocol.

### 3.1 Core Components

* **User Interface (UI):** The front-end application (web, mobile, chat client) through which the user interacts. It sends requests to the Host Agent.
* **Host (Multi-Agent) Agent:**
    * **Function:** The central orchestrator and user-facing agent. It receives user requests, interprets intent, decomposes tasks, discovers and calls specialized agents, aggregates their responses, and synthesizes the final user-facing reply.
    * **A2A Role:** Acts as an A2A **Server** for user requests (if the UI is an A2A Client) and an A2A **Client** for all calls to specialized agents.
* **Specialized Agents (A2A Servers):**
    * Independent, focused AI agents, each specializing in a particular domain or task.
    * They expose their capabilities and interaction protocols via **Agent Cards**.
    * **Examples:**
        * **News Aggregator Agent:** Retrieves and summarizes news articles.
        * **Weather Agent:** Provides weather forecasts and current conditions.
        * **Calendar & Schedule Agent:** Manages personal calendar events and reminders.
        * **Knowledge Base Agent:** Accesses and retrieves factual information from a knowledge source.
        * **Recommendation Agent:** Offers personalized suggestions (e.g., movies, books).
    * **A2A Role:** Primarily A2A **Servers** (receiving requests from the Host or other specialized agents), but can also act as A2A **Clients** if they need to delegate sub-tasks to other specialized agents.
* **Agent Registry / Discovery Service:**
    * **Function:** A centralized directory where all specialized agents register their **Agent Cards** (containing their capabilities, endpoint URLs, etc.). The Host Agent (and other specialized agents) query this service to dynamically discover and locate necessary agents.
    * **A2A Role:** Not an A2A agent itself, but a crucial supporting service for the A2A ecosystem.

### 3.2 System Diagram
```mermaid
                 +---------------------------+
                 |       User Interface      |
                 | (Web App, Mobile App, etc.)|
                 +------------+--------------+
                              | User Requests (e.g., HTTP/S, WebSocket)
                              V
                 +---------------------------+
                 |                           |
                 |   **Host (Multi-Agent) Agent**
                 |   (Entry Point, Orchestrator)
                 |   - Intent Recognition    |
                 |   - Task Decomposition    |
                 |   - Agent Discovery & Call|
                 |   - Result Aggregation    |
                 +------------+--------------+
                              |
                              |  A2A Calls (Host acts as A2A Client)
                              V
  +-------------------------------------------------------+
  |                                                       |
  |   +-------------------+     +-------------------+     +-------------------+
  |   |                   |     |                   |     |                   |
  |   |  News Aggregator  |     |   Weather Agent   |     | Calendar & Schedule |
  |   |     (A2A Server)  |     |    (A2A Server)   |     |    (A2A Server)     |
  |   |                   |     |                   |     |                   |
  |   +-------------------+     +-------------------+     +-------------------+
  |           ^ (A2A)               ^ (A2A)                       ^ (A2A)
  |           |                     |                             |
  |           |             *Agent A calling Agent C scenario* |
  |           |                                                   |
  |           |             +-------------------+                 |
  |           |             |   Knowledge Base  |                 |
  |           |             |    (A2A Server)   <-----------------+
  |           |             |                   |  (Calendar Agent acts as A2A Client to KB Agent)
  |           |             +-------------------+
  |           |
  |   +-------------------+     +-------------------+
  |   |                   |     |                   |
  |   | Other Specialized |     |                   |
  |   |  Agents (A2A Srv) |     | Recommendation    |
  |   |                   |     |    (A2A Server)   |
  |   +-------------------+     +-------------------+
  |                                                       |
  +-------------------------------------------------------+
            ^
            | Agent Cards Registration / Discovery Queries
            |
 +-----------------------------------+
 |                                   |
 |   **Agent Registry / Discovery Service**
 |   - Stores Agent Cards            |
 |   - Provides Discovery API        |
 +-----------------------------------+

```
## 4. Detailed Functional Requirements

### 4.1 Host (Multi-Agent) Agent Requirements

* **FR-HOST-001: User Request Reception:** The Host Agent MUST be capable of receiving user requests from the UI via a defined API (e.g., HTTP/S POST, WebSocket).
* **FR-HOST-002: Intent Recognition:** The Host Agent MUST accurately identify the user's intent(s) from natural language input.
* **FR-HOST-003: Task Decomposition:** The Host Agent MUST decompose complex multi-intent requests into atomic sub-tasks.
* **FR-HOST-004: Agent Discovery:** The Host Agent MUST query the Agent Registry to discover specialized agents capable of fulfilling identified sub-tasks. It should be able to perform semantic searches based on required capabilities.
* **FR-HOST-005: Task Delegation (A2A Client):** The Host Agent MUST construct and send A2A requests to appropriate specialized agents based on discovered capabilities and extracted parameters.
* **FR-HOST-006: Parallel/Sequential Execution:** The Host Agent MUST manage the execution flow of delegated tasks, supporting both parallel and sequential execution as required by dependencies.
* **FR-HOST-007: Result Aggregation:** The Host Agent MUST collect and aggregate responses from all called specialized agents.
* **FR-HOST-008: Response Synthesis:** The Host Agent MUST synthesize a single, coherent, and natural language response from the aggregated results for the user.
* **FR-HOST-009: Error Handling & Fallback:** The Host Agent MUST gracefully handle errors or failures from specialized agents (e.g., retries, alternative agent selection, informing the user).
* **FR-HOST-010: State Management:** The Host Agent SHOULD maintain conversational context across multiple turns for enhanced personalization and continuity.

### 4.2 Specialized Agent Requirements (General)

* **FR-AGENT-001: A2A Server Interface:** Each specialized agent MUST expose its capabilities as an A2A Server, adhering to the A2A protocol (e.g., JSON-RPC 2.0 over HTTP/S).
* **FR-AGENT-002: Agent Card Publication:** Each specialized agent MUST publish an accurate and up-to-date Agent Card to the Agent Registry upon startup. This card MUST detail its name, description, endpoint URL, and a comprehensive list of its callable methods (skills) with input/output schemas.
* **FR-AGENT-003: Task Execution:** Each specialized agent MUST possess the internal logic and resources to execute its domain-specific tasks.
* **FR-AGENT-004: A2A Client Capability (Optional for all, but required for hierarchical calls):** Any specialized agent that needs to delegate sub-tasks to other specialized agents MUST also implement A2A Client capabilities, including agent discovery.
* **FR-AGENT-005: Response Generation:** Each specialized agent MUST return a well-formatted A2A response (success or error) to the calling agent (Host or another specialized agent).

### 4.3 Agent Registry / Discovery Service Requirements

* **FR-REG-001: Agent Registration API:** The Registry MUST provide an API for specialized agents to register and update their Agent Cards.
* **FR-REG-002: Agent Discovery API:** The Registry MUST provide an API for agents (Host or specialized) to query and discover other agents based on capabilities, names, or other metadata.
* **FR-REG-003: Agent Deregistration:** The Registry SHOULD support automatic or manual deregistration of agents (e.g., upon graceful shutdown or after a timeout for inactive agents).
* **FR-REG-004: High Availability:** The Registry SHOULD be highly available to ensure continuous agent discovery.

## 5. Illustrative Scenario: Complex Information Retrieval & Scheduling

This scenario demonstrates the hierarchical delegation capability, where Agent A calls Agent C.

**Current Context:** Current time is Tuesday, July 15, 2025 at 1:36:41 AM IST. Current location is Bengaluru, Karnataka, India.

### 5.1 Scenario Steps

1.  **User Request:** User asks: "What's the weather like in Bengaluru today, and can you schedule a reminder for me to call John Doe about the project status next Monday at 10 AM IST?"

2.  **Host Agent (Entry Point) Receives Request:**
    * **FR-HOST-001:** Receives the natural language request.
    * **FR-HOST-002:** Identifies two primary intents:
        * `GetWeather`: location="Bengaluru", date="today"
        * `AddReminder`: event="Call John Doe about project status", time="next Monday 10 AM IST"
    * **FR-HOST-003:** Decomposes into two concurrent sub-tasks.

3.  **Host Agent Delegates to Weather Agent:**
    * **FR-HOST-004:** Queries Agent Registry for "weather information" capability.
    * **FR-HOST-005:** Constructs and sends an A2A request to the **Weather Agent**.
        * Method: `getWeather`
        * Parameters: `{"location": "Bengaluru", "date": "2025-07-15"}` (Host resolves "today" to current date).

4.  **Weather Agent Processes Request:**
    * **FR-AGENT-001:** Receives the A2A request.
    * **FR-AGENT-003:** Queries its internal weather data source.
    * **FR-AGENT-005:** Returns a success A2A response to the Host Agent:
        * Result: `"Current weather in Bengaluru (July 15, 2025): 28°C, Partly Cloudy, light breeze."`

5.  **Host Agent Delegates to Calendar & Schedule Agent:**
    * **FR-HOST-004:** Queries Agent Registry for "schedule/calendar management" capability.
    * **FR-HOST-005:** Constructs and sends an A2A request to the **Calendar & Schedule Agent**.
        * Method: `addReminder`
        * Parameters: `{"event_description": "Call John Doe about project status", "datetime": "2025-07-21T10:00:00+05:30"}` (Host resolves "next Monday 10 AM IST" to a specific ISO 8601 timestamp in Bengaluru's timezone).

6.  **Calendar & Schedule Agent Processes Request (Agent A becomes Client to Agent C):**
    * **FR-AGENT-001:** Receives the `addReminder` request.
    * **FR-AGENT-003:** Analyzes the event description ("Call John Doe about project status").
    * **FR-AGENT-004 (Hierarchical Call):** Determines it needs to resolve "John Doe" to a full contact record or confirm "project status" details.
        * **FR-AGENT-004:** It queries the Agent Registry for an agent with "contact lookup" or "project details" capabilities.
        * **FR-AGENT-004:** Discovers and calls the **Knowledge Base Agent** (acting as **Agent C**).
            * Method: `lookupContact`
            * Parameters: `{"name_keywords": "John Doe"}`
    * **Knowledge Base Agent (Agent C) Processes Request:**
        * **FR-AGENT-001:** Receives the `lookupContact` request.
        * **FR-AGENT-003:** Queries its internal contact/CRM database.
        * **FR-AGENT-005:** Returns a success A2A response to the Calendar & Schedule Agent:
            * Result: `{"full_name": "John Doe", "department": "Sales", "project_id": "P-789"}` (assuming it found a matching John Doe associated with a project).
    * **Calendar & Schedule Agent (Agent A) Continues Processing:**
        * Receives the lookup result from the Knowledge Base Agent.
        * Uses the resolved `full_name` and `project_id` to refine the reminder.
        * **FR-AGENT-003:** Interacts with the user's personal calendar API to add the event.
        * **FR-AGENT-005:** Returns a success A2A response to the Host Agent:
            * Result: `"Reminder set: Call John Doe (Sales, Project P-789) on Monday, July 21, 2025 at 10:00 AM IST."`

7.  **Host Agent Aggregates & Synthesizes Response:**
    * **FR-HOST-007:** Receives responses from both Weather Agent and Calendar & Schedule Agent.
    * **FR-HOST-008:** Synthesizes a unified response.

8.  **Final Response to User:**
    * **FR-HOST-009:** The Host Agent sends the synthesized response to the User Interface:
        * "Currently in Bengaluru (July 15, 2025), it's 28°C and partly cloudy. I've also set a reminder for you to call John Doe (Sales, Project P-789) next Monday, July 21, 2025, at 10:00 AM IST."

This detailed scenario illustrates the collaborative nature of the multi-agent system, the role of the Host Agent as the central orchestrator, and the crucial capability for specialized agents to act as clients to other specialized agents when more granular expertise or data is required.