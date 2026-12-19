package androidx.constraintlayout.solver.state;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintReference {

    class IncorrectConstraintException extends Exception {
        private final ArrayList<String> mErrors;
        final /* synthetic */ ConstraintReference this$0;

        public IncorrectConstraintException(ConstraintReference r1, ArrayList<String> r2) {
            this.mErrors = r2;
        }

        public ArrayList<String> getErrors() {
            return this.mErrors;
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "IncorrectConstraintException: " + this.mErrors.toString();
        }
    }
}
