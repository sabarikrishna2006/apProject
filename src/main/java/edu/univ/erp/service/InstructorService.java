package edu.univ.erp.service;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.auth.Session;
import edu.univ.erp.database.GradeDAO;
import java.util.logging.Level;
import java.util.logging.Logger;

public class InstructorService {
    private static final Logger logger = Logger.getLogger(InstructorService.class.getName());
    private GradeDAO gradeDAO = new GradeDAO();

    public static class GradeResult {
        public boolean success;
        public String message;

        public GradeResult(boolean success, String message) {
            this.success = success;
            this.message = message;
        }
    }

    public GradeResult enterScore(int enrollmentId, int sectionId, String component, double score, double maxScore) {
        // Check if modifications are allowed
        if (!AccessControl.canModifyData()) {
            return new GradeResult(false, "System is in maintenance mode. Grade entry is currently disabled.");
        }

        Session session = Session.getInstance();
        int instructorId = session.getUserId();

        // Verify instructor owns this section
        if (!AccessControl.instructorOwnsSection(instructorId, sectionId)) {
            return new GradeResult(false, "You do not have permission to grade this section.");
        }

        // Validate scores
        if (score < 0 || maxScore <= 0 || score > maxScore) {
            return new GradeResult(false, "Invalid score values. Score must be between 0 and max score.");
        }

        try {
            boolean saved = gradeDAO.saveGrade(enrollmentId, component, score, maxScore);
            if (saved) {
                return new GradeResult(true, "Score saved successfully.");
            } else {
                return new GradeResult(false, "Failed to save score. Please try again.");
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error saving score", e);
            return new GradeResult(false, "An error occurred while saving the score.");
        }
    }

    public GradeResult computeFinalGrade(int enrollmentId, int sectionId) {
        // Check if modifications are allowed
        if (!AccessControl.canModifyData()) {
            return new GradeResult(false, "System is in maintenance mode.");
        }

        Session session = Session.getInstance();
        int instructorId = session.getUserId();

        // Verify instructor owns this section
        if (!AccessControl.instructorOwnsSection(instructorId, sectionId)) {
            return new GradeResult(false, "You do not have permission to grade this section.");
        }

        try {
            // Get all component scores
            // Grading scheme: Quiz 20%, Midterm 30%, EndSem 50%
            Double quizScore = gradeDAO.getScore(enrollmentId, "Quiz");
            Double midtermScore = gradeDAO.getScore(enrollmentId, "Midterm");
            Double endsemScore = gradeDAO.getScore(enrollmentId, "EndSem");

            if (quizScore == null || midtermScore == null || endsemScore == null) {
                return new GradeResult(false, "All component scores must be entered before computing final grade.");
            }

            // Calculate weighted average (scores returned as percentages 0-100)
            double finalPercentage = (quizScore * 0.20) + (midtermScore * 0.30) + (endsemScore * 0.50);

            // Convert to letter grade
            String letterGrade = getLetterGrade(finalPercentage);

            // Save final grade
            boolean saved = gradeDAO.saveFinalGrade(enrollmentId, letterGrade);

            if (saved) {
                return new GradeResult(true, "Final grade computed: " + letterGrade);
            } else {
                return new GradeResult(false, "Failed to save final grade.");
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error computing final grade", e);
            return new GradeResult(false, "An error occurred while computing the final grade.");
        }
    }

    private String getLetterGrade(double percentage) {
        if (percentage >= 90) return "A";
        else if (percentage >= 80) return "A-";
        else if (percentage >= 75) return "B+";
        else if (percentage >= 70) return "B";
        else if (percentage >= 65) return "B-";
        else if (percentage >= 60) return "C+";
        else if (percentage >= 55) return "C";
        else if (percentage >= 50) return "C-";
        else if (percentage >= 45) return "D";
        else return "F";
    }
}

