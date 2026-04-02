<!--
  Sync Impact Report:
  - Version change: [CONSTITUTION_VERSION_OLD] → 1.0.0
  - List of modified principles:
    - [PRINCIPLE_1_NAME] → I. Independent User Stories
    - [PRINCIPLE_2_NAME] → II. Priority-Based Development
    - [PRINCIPLE_3_NAME] → III. Constitutional Gates
    - [PRINCIPLE_4_NAME] → IV. Modular Structure
    - [PRINCIPLE_5_NAME] → V. Traceable Task ID System
  - Added sections: Core Principles, Development Lifecycle, Documentation Standards, Governance
  - Removed sections: N/A
  - Templates requiring updates (✅ updated / ⚠ pending):
    - .specify/templates/plan-template.md ✅
    - .specify/templates/spec-template.md ✅
    - .specify/templates/tasks-template.md ✅
  - Follow-up TODOs: N/A
-->

# github-spec-kit-demo Constitution

## Core Principles

### I. Independent User Stories
Every user journey must be defined as an independently testable and deliverable slice of functionality.
Rationale: Ensures continuous delivery of value and prevents monolithic, untestable features.

### II. Priority-Based Development
Features and tasks MUST be prioritized (P1, P2, P3). P1 (MVP) stories are completed first to establish a functional core before adding enhancements.
Rationale: Focuses resources on the most critical user needs and guarantees a viable product early in the cycle.

### III. Constitutional Gates
All implementation plans MUST undergo a "Constitution Check" before research (Phase 0) and after design (Phase 1). Any violations must be explicitly justified in the plan.
Rationale: Maintains architectural integrity and prevents "principle drift" during the fast-paced development process.

### IV. Modular Structure
Source code and tests MUST follow a clear, modular hierarchy (e.g., `src/models`, `src/services`, `tests/contract`). Web and mobile components must be logically separated.
Rationale: Improves maintainability, enables parallel development, and simplifies testing of individual components.

### V. Traceable Task ID System
Every development task MUST have a unique ID (e.g., T001) and be linked to a specific user story (e.g., US1).
Rationale: Provides clear traceability from user requirements to implementation steps and facilitates progress tracking.

## Development Lifecycle

Implementation follows a structured 4-phase approach:
1. **Phase 0: Research** - Initial technical investigation and feasibility study.
2. **Phase 1: Design** - Detailed specification, data modeling, and contract definition.
3. **Phase 2: Tasks** - Breakdown of requirements into actionable, ID-tagged tasks.
4. **Phase 3: Implementation** - Execution of tasks following the priority order and story independence rules.

## Documentation Standards

All specifications and plans must use the standard templates provided in `.specify/templates/`.
- `spec.md`: User-centric requirements and acceptance scenarios.
- `plan.md`: Technical approach and architectural decisions.
- `tasks.md`: Granular execution steps with traceability.

## Governance

### Amendment Procedure
The constitution may be amended by updating `.specify/memory/constitution.md`. All amendments must be accompanied by a Sync Impact Report and a version bump.

### Versioning Policy
- **MAJOR**: Backward incompatible governance/principle removals or redefinitions.
- **MINOR**: New principle/section added or materially expanded guidance.
- **PATCH**: Clarifications, wording, typo fixes, non-semantic refinements.

### Compliance Review
Implementation plans are reviewed against the constitution at defined gates. Non-compliant plans cannot proceed without executive justification.

**Version**: 1.0.0 | **Ratified**: 2026-04-02 | **Last Amended**: 2026-04-02
