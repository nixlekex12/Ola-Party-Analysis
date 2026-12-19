package com.google.firebase.messaging;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
final class TopicOperation {
    private static final Pattern TOPIC_NAME_REGEXP = null;
    private final String operation;
    private final String serializedString;
    private final String topic;

    static {
        TOPIC_NAME_REGEXP = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");
    }

    private TopicOperation(String r2, String r3) {
        this.topic = normalizeTopicOrThrow(r3, r2);
        this.operation = r2;
        this.serializedString = r2 + "!" + r3;
    }

    @Nullable
    static TopicOperation from(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return null;
    L5:
        String[] r4 = r3.split("!", -1);
        if (r4.length == 2) goto L9;
        return null;
    L9:
        return new TopicOperation(r4[0], r4[1]);
    }

    @NonNull
    private static String normalizeTopicOrThrow(String r3, String r4) {
        if (r3 != null) goto L5;
    L7:
        if (r3 == null) goto L12;
        if (TOPIC_NAME_REGEXP.matcher(r3).matches() == false) goto L12;
        return r3;
    L12:
        throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", new Object[]{r3, "[a-zA-Z0-9-_.~%]{1,900}"}));
    L5:
        if (r3.startsWith("/topics/") == false) goto L7;
        Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", new Object[]{r4}));
        r3 = r3.substring(8);
        goto L7
    }

    public static TopicOperation subscribe(@NonNull String r2) {
        return new TopicOperation("S", r2);
    }

    public static TopicOperation unsubscribe(@NonNull String r2) {
        return new TopicOperation("U", r2);
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof TopicOperation) == true) goto L5;
        return false;
    L5:
        TopicOperation r5 = (TopicOperation) r4;
        if (this.topic.equals(r5.topic) == true) goto L8;
        return false;
    L8:
        if (this.operation.equals(r5.operation) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public String getOperation() {
        return this.operation;
    }

    public String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.operation, this.topic});
    }

    public String serialize() {
        return this.serializedString;
    }
}
