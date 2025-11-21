package com.stemlink.tutor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SessionRequest {
    private final String studentId, mentorId, subject, sessionNotes;
    private List<String> materialsNeeded;
    private boolean isUrgent;
    private LocalDateTime preferredTime;
    private int maxStudents;

    private SessionRequest(Builder builder) {
        this.studentId = builder.studentId;
        this.mentorId = builder.mentorId;
        this.subject = builder.subject;
        this.sessionNotes = builder.sessionNotes;
        this.materialsNeeded = List.copyOf(builder.materialsNeeded);
        this.isUrgent = builder.isUrgent;
        this.preferredTime = builder.preferredTime;
        this.maxStudents = builder.maxStudents;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SessionRequest {\n");
        sb.append("  Student: ").append(studentId).append(" | Mentor: ").append(mentorId).append("\n");
        sb.append("  Subject: ").append(subject).append("\n");
        sb.append("  Type: ").append(maxStudents > 1 ? "Group (max " + maxStudents + " students)" : "Individual")
                .append(" | Urgent: ").append(isUrgent ? "Yes" : "No").append("\n");
        sb.append("  Notes: ").append(sessionNotes.isBlank() ? "(none)" : sessionNotes).append("\n");
        sb.append("  Materials: ").append(materialsNeeded.isEmpty() ? "(none)" : materialsNeeded).append("\n");
        sb.append("  Preferred Time: ").append(preferredTime == null ? "Not specified" : DateTimeUtils.formatDateTime(preferredTime)).append("\n");
        sb.append("}");

        return sb.toString();
    }

    public String getStudentId() { return studentId; }
    public String getMentorId() { return mentorId; }
    public String getSubject() { return subject; }
    public String getSessionNotes() { return sessionNotes; }
    public List<String> getMaterialsNeeded() { return materialsNeeded; }
    public boolean isUrgent() { return isUrgent; }
    public LocalDateTime getPreferredTime() { return preferredTime; }
    public int getMaxStudents() { return maxStudents; }

    public static class Builder {
        // Required parameters (final)
        private final String studentId;
        private final String mentorId;
        private final String subject;

        // Optional parameters (with defaults)
        private String sessionNotes = "";
        private List<String> materialsNeeded = new ArrayList<>();
        private boolean isUrgent = false;
        private LocalDateTime preferredTime = null;
        private int maxStudents = 1;

        // Constructor with required parameters
        public Builder(String studentId, String mentorId, String subject) {
            this.studentId = studentId;
            this.mentorId = mentorId;
            this.subject = subject;
        }

        // Fluent setter methods
        public Builder sessionNotes(String notes) { this.sessionNotes = notes; return this; }
        public Builder materialsNeeded(List<String> materials) { this.materialsNeeded = new ArrayList<>(materials); return this; }
        public Builder isUrgent(boolean urgent) { this.isUrgent = urgent; return this; }
        public Builder preferredTime(LocalDateTime time) { this.preferredTime = time; return this; }
        public Builder maxStudents(int max) { this.maxStudents = max; return this; }

        // Build with validation
        public SessionRequest build() {
            if (subject == null || subject.isBlank()) {
                throw new IllegalArgumentException("Subject must not be empty");
            }
            if (maxStudents > 1 && maxStudents < 2) {
                throw new IllegalArgumentException("Group sessions must allow at least 2 students");
            }
            if (isUrgent && preferredTime != null) {
                if (preferredTime.isAfter(LocalDateTime.now().plusDays(7))) {
                    throw new IllegalArgumentException("Urgent sessions cannot be scheduled more than 7 days in advance");
                }
            }
            return new SessionRequest(this);
        }
    }

}

