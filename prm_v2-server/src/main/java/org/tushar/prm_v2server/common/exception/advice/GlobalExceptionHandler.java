package org.tushar.prm_v2server.common.exception.advice;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.tushar.prm_v2server.auth.exception.DuplicateEmailException;
import org.tushar.prm_v2server.auth.exception.DuplicateUsernameException;
import org.tushar.prm_v2server.auth.exception.InvalidCurrentPasswordException;
import org.tushar.prm_v2server.auth.exception.RoleNotFoundException;
import org.tushar.prm_v2server.auth.exception.UserNotFoundException;
import org.tushar.prm_v2server.employee.exception.EmployeeNotFoundException;
import org.tushar.prm_v2server.employee.skill.exception.DuplicateEmployeeSkillException;
import org.tushar.prm_v2server.employee.skill.exception.EmployeeSkillNotFoundException;
import org.tushar.prm_v2server.profile.exception.InvalidManagerAssignmentException;
import org.tushar.prm_v2server.profile.exception.UserProfileNotFoundException;
import org.tushar.prm_v2server.project.exception.DuplicateProjectNameException;
import org.tushar.prm_v2server.project.exception.ProjectManagerNotEligibleException;
import org.tushar.prm_v2server.project.exception.ProjectNotFoundException;
import org.tushar.prm_v2server.project.milestone.exception.MilestoneCreationNotAllowedException;
import org.tushar.prm_v2server.project.milestone.exception.MilestoneNotFoundException;
import org.tushar.prm_v2server.skill.exception.SkillNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleValidation(MethodArgumentNotValidException ex) {
        String detail = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, detail);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problemDetail);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ProblemDetail> handleAuthentication(AuthenticationException ex) {
        ProblemDetail problemDetail =
                ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(problemDetail);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ProblemDetail> handleAccessDenied(AccessDeniedException ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.FORBIDDEN, "You do not have permission to perform this action");
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(problemDetail);
    }

    @ExceptionHandler({DuplicateUsernameException.class, DuplicateEmailException.class,
            DuplicateEmployeeSkillException.class, DuplicateProjectNameException.class})
    public ResponseEntity<ProblemDetail> handleDuplicate(RuntimeException ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(problemDetail);
    }

    @ExceptionHandler(RoleNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleRoleNotFound(RoleNotFoundException ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problemDetail);
    }

    @ExceptionHandler({EmployeeNotFoundException.class, SkillNotFoundException.class,
            EmployeeSkillNotFoundException.class, UserProfileNotFoundException.class,
            UserNotFoundException.class, ProjectNotFoundException.class, MilestoneNotFoundException.class})
    public ResponseEntity<ProblemDetail> handleResourceNotFound(RuntimeException ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problemDetail);
    }

    @ExceptionHandler(InvalidCurrentPasswordException.class)
    public ResponseEntity<ProblemDetail> handleInvalidCurrentPassword(InvalidCurrentPasswordException ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problemDetail);
    }

    @ExceptionHandler(InvalidManagerAssignmentException.class)
    public ResponseEntity<ProblemDetail> handleInvalidManagerAssignment(InvalidManagerAssignmentException ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problemDetail);
    }

    @ExceptionHandler({ProjectManagerNotEligibleException.class, MilestoneCreationNotAllowedException.class})
    public ResponseEntity<ProblemDetail> handleBusinessRuleViolation(RuntimeException ex) {
        ProblemDetail problemDetail =
                ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT, ex.getMessage());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(problemDetail);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> handleGeneric(Exception ex) {
        ProblemDetail problemDetail =
                ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(problemDetail);
    }
}
