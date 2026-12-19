package org.twebrtc;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class MediaConstraints {
    public final List<KeyValuePair> mandatory;
    public final List<KeyValuePair> optional;

    public static class KeyValuePair {
        public final String key;
        public final String value;

        public KeyValuePair(String r1, String r2) {
            this.key = r1;
            this.value = r2;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L17:
            return false;
        L8:
            if (KeyValuePair.class != r5.getClass()) goto L17;
            KeyValuePair r6 = (KeyValuePair) r5;
            if (this.key.equals(r6.key) == true) goto L13;
        L15:
            return false;
        L13:
            if (this.value.equals(r6.value) == false) goto L15;
            return true;
        }

        @CalledByNative("KeyValuePair")
        public String getKey() {
            return this.key;
        }

        @CalledByNative("KeyValuePair")
        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int r0 = this.key.hashCode();
            return this.value.hashCode() + r0;
        }

        public String toString() {
            return this.key + ": " + this.value;
        }
    }

    public MediaConstraints() {
        this.mandatory = new ArrayList();
        this.optional = new ArrayList();
    }

    public static String stringifyKeyValuePairList(List<KeyValuePair> r4) {
        StringBuilder r0 = new StringBuilder("[");
        Iterator<KeyValuePair> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        KeyValuePair r1 = r5.next();
        if (r0.length() <= 1) goto L8;
        r0.append(", ");
    L8:
        r0.append(r1.toString());
        goto L4
    L9:
        r0.append("]");
        return r0.toString();
    }

    @CalledByNative
    public List<KeyValuePair> getMandatory() {
        return this.mandatory;
    }

    @CalledByNative
    public List<KeyValuePair> getOptional() {
        return this.optional;
    }

    public String toString() {
        StringBuilder r0 = com.android.tools.r8.a.a("mandatory: ");
        r0.append(stringifyKeyValuePairList(this.mandatory));
        r0.append(", optional: ");
        r0.append(stringifyKeyValuePairList(this.optional));
        return r0.toString();
    }
}
