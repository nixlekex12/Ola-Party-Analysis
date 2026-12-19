package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ActivityInfo extends AndroidMessage<ActivityInfo, Builder> {
    public static final ProtoAdapter<ActivityInfo> ADAPTER = null;
    public static final Parcelable.Creator<ActivityInfo> CREATOR = null;
    public static final String DEFAULT_CLIENT_LINK = "";
    public static final String DEFAULT_DESC = "";
    public static final Long DEFAULT_END_TIME = null;
    public static final String DEFAULT_IMAGE = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_POST_REWARD_TITLE = "";
    public static final String DEFAULT_REWARD = "";
    public static final String DEFAULT_RULE = "";
    public static final Long DEFAULT_START_TIME = null;
    public static final String DEFAULT_USER_REWARD_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 30)
    public final String client_link;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String post_reward_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> reward_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 24)
    public final List<Integer> rgb;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String rule;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 13)
    public final List<String> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String user_reward_title;

    public static final class Builder extends Message.Builder<ActivityInfo, Builder> {
        public String client_link;
        public String desc;
        public long end_time;
        public String image;
        public String name;
        public String post_reward_title;
        public String reward;
        public List<String> reward_image;
        public List<Integer> rgb;
        public String rule;
        public long start_time;
        public List<String> tags;
        public String user_reward_title;

        public Builder() {
            this.reward_image = Internal.newMutableList();
            this.tags = Internal.newMutableList();
            this.rgb = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ActivityInfo build() {
            return new ActivityInfo(this.name, this.image, Long.valueOf(this.start_time), Long.valueOf(this.end_time), this.rule, this.reward, this.reward_image, this.tags, this.user_reward_title, this.post_reward_title, this.desc, this.rgb, this.client_link, super.buildUnknownFields());
        }

        public Builder client_link(String r1) {
            this.client_link = r1;
            return this;
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder image(String r1) {
            this.image = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder post_reward_title(String r1) {
            this.post_reward_title = r1;
            return this;
        }

        public Builder reward(String r1) {
            this.reward = r1;
            return this;
        }

        public Builder reward_image(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.reward_image = r1;
            return this;
        }

        public Builder rgb(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.rgb = r1;
            return this;
        }

        public Builder rule(String r1) {
            this.rule = r1;
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder tags(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }

        public Builder user_reward_title(String r1) {
            this.user_reward_title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ActivityInfo> r0 = ProtoAdapter.newMessageAdapter(ActivityInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_START_TIME = 0L;
        DEFAULT_END_TIME = 0L;
    }

    public ActivityInfo(String r16, String r17, Long r18, Long r19, String r20, String r21, List<String> r22, List<String> r23, String r24, String r25, String r26, List<Integer> r27, String r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public ActivityInfo(String r2, String r3, Long r4, Long r5, String r6, String r7, List<String> r8, List<String> r9, String r10, String r11, String r12, List<Integer> r13, String r14, ByteString r15) {
        super(ADAPTER, r15);
        this.name = r2;
        this.image = r3;
        this.start_time = r4;
        this.end_time = r5;
        this.rule = r6;
        this.reward = r7;
        this.reward_image = Internal.immutableCopyOf("reward_image", r8);
        this.tags = Internal.immutableCopyOf("tags", r9);
        this.user_reward_title = r10;
        this.post_reward_title = r11;
        this.desc = r12;
        this.rgb = Internal.immutableCopyOf("rgb", r13);
        this.client_link = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActivityInfo) == true) goto L8;
        return false;
    L8:
        ActivityInfo r6 = (ActivityInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.name, r6.name) == false) goto L37;
        if (Internal.equals(this.image, r6.image) == false) goto L37;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L37;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L37;
        if (Internal.equals(this.rule, r6.rule) == false) goto L37;
        if (Internal.equals(this.reward, r6.reward) == false) goto L37;
        if (this.reward_image.equals(r6.reward_image) == false) goto L37;
        if (this.tags.equals(r6.tags) == false) goto L37;
        if (Internal.equals(this.user_reward_title, r6.user_reward_title) == false) goto L37;
        if (Internal.equals(this.post_reward_title, r6.post_reward_title) == false) goto L37;
        if (Internal.equals(this.desc, r6.desc) == false) goto L37;
        if (this.rgb.equals(r6.rgb) == false) goto L37;
        if (Internal.equals(this.client_link, r6.client_link) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.image;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.start_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.end_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.rule;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.reward;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((((r17 + r19) * 37) + this.reward_image.hashCode()) * 37) + this.tags.hashCode()) * 37;
        String r21 = this.user_reward_title;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.post_reward_title;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.desc;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this.rgb.hashCode()) * 37;
        String r30 = this.client_link;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.name = this.name;
        r0.image = this.image;
        r0.start_time = this.start_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.rule = this.rule;
        r0.reward = this.reward;
        r0.reward_image = Internal.copyOf(this.reward_image);
        r0.tags = Internal.copyOf(this.tags);
        r0.user_reward_title = this.user_reward_title;
        r0.post_reward_title = this.post_reward_title;
        r0.desc = this.desc;
        r0.rgb = Internal.copyOf(this.rgb);
        r0.client_link = this.client_link;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
