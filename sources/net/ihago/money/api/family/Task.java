package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Task extends AndroidMessage<Task, Builder> {
    public static final ProtoAdapter<Task> ADAPTER = null;
    public static final Parcelable.Creator<Task> CREATOR = null;
    public static final String DEFAULT_APP = "";
    public static final String DEFAULT_COUNTRY = "";
    public static final Long DEFAULT_CREATEDAT = null;
    public static final Long DEFAULT_FAMILYLV = null;
    public static final Long DEFAULT_GOAL = null;
    public static final Integer DEFAULT_MEMBERLV = null;
    public static final String DEFAULT_MODIFIER = "";
    public static final Long DEFAULT_REWARD = null;
    public static final Integer DEFAULT_SUBTYPE = null;
    public static final String DEFAULT_TASKID = "";
    public static final Integer DEFAULT_TYPE = null;
    public static final Long DEFAULT_UPDATEDAT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 39)
    public final String app;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 37)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 17)
    public final Long createdAt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 36)
    public final Long familyLv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long goal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 38)
    public final Integer memberLv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String modifier;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer subType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String taskID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final Map<String, String> title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long updatedAt;

    public static final class Builder extends Message.Builder<Task, Builder> {
        public String app;
        public String country;
        public long createdAt;
        public Map<String, String> desc;
        public long familyLv;
        public long goal;
        public int memberLv;
        public String modifier;
        public long reward;
        public int subType;
        public String taskID;
        public Map<String, String> title;
        public int type;
        public long updatedAt;

        public Builder() {
            this.desc = Internal.newMutableMap();
            this.title = Internal.newMutableMap();
        }

        public Builder app(String r1) {
            this.app = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Task build() {
            return new Task(this.taskID, Integer.valueOf(this.type), Integer.valueOf(this.subType), this.desc, Long.valueOf(this.goal), Long.valueOf(this.reward), this.title, this.modifier, Long.valueOf(this.createdAt), Long.valueOf(this.updatedAt), Long.valueOf(this.familyLv), this.country, Integer.valueOf(this.memberLv), this.app, super.buildUnknownFields());
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder createdAt(Long r3) {
            this.createdAt = r3.longValue();
            return this;
        }

        public Builder desc(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.desc = r1;
            return this;
        }

        public Builder familyLv(Long r3) {
            this.familyLv = r3.longValue();
            return this;
        }

        public Builder goal(Long r3) {
            this.goal = r3.longValue();
            return this;
        }

        public Builder memberLv(Integer r1) {
            this.memberLv = r1.intValue();
            return this;
        }

        public Builder modifier(String r1) {
            this.modifier = r1;
            return this;
        }

        public Builder reward(Long r3) {
            this.reward = r3.longValue();
            return this;
        }

        public Builder subType(Integer r1) {
            this.subType = r1.intValue();
            return this;
        }

        public Builder taskID(String r1) {
            this.taskID = r1;
            return this;
        }

        public Builder title(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.title = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder updatedAt(Long r3) {
            this.updatedAt = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Task> r0 = ProtoAdapter.newMessageAdapter(Task.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_SUBTYPE = 0;
        DEFAULT_GOAL = 0L;
        DEFAULT_REWARD = 0L;
        DEFAULT_CREATEDAT = 0L;
        DEFAULT_UPDATEDAT = 0L;
        DEFAULT_FAMILYLV = 0L;
        DEFAULT_MEMBERLV = 0;
    }

    public Task(String r17, Integer r18, Integer r19, Map<String, String> r20, Long r21, Long r22, Map<String, String> r23, String r24, Long r25, Long r26, Long r27, String r28, Integer r29, String r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public Task(String r4, Integer r5, Integer r6, Map<String, String> r7, Long r8, Long r9, Map<String, String> r10, String r11, Long r12, Long r13, Long r14, String r15, Integer r16, String r17, ByteString r18) {
        super(ADAPTER, r18);
        this.taskID = r4;
        this.type = r5;
        this.subType = r6;
        this.desc = Internal.immutableCopyOf("desc", r7);
        this.goal = r8;
        this.reward = r9;
        this.title = Internal.immutableCopyOf("title", r10);
        this.modifier = r11;
        this.createdAt = r12;
        this.updatedAt = r13;
        this.familyLv = r14;
        this.country = r15;
        this.memberLv = r16;
        this.app = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Task) == true) goto L8;
        return false;
    L8:
        Task r6 = (Task) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.taskID, r6.taskID) == false) goto L39;
        if (Internal.equals(this.type, r6.type) == false) goto L39;
        if (Internal.equals(this.subType, r6.subType) == false) goto L39;
        if (this.desc.equals(r6.desc) == false) goto L39;
        if (Internal.equals(this.goal, r6.goal) == false) goto L39;
        if (Internal.equals(this.reward, r6.reward) == false) goto L39;
        if (this.title.equals(r6.title) == false) goto L39;
        if (Internal.equals(this.modifier, r6.modifier) == false) goto L39;
        if (Internal.equals(this.createdAt, r6.createdAt) == false) goto L39;
        if (Internal.equals(this.updatedAt, r6.updatedAt) == false) goto L39;
        if (Internal.equals(this.familyLv, r6.familyLv) == false) goto L39;
        if (Internal.equals(this.country, r6.country) == false) goto L39;
        if (Internal.equals(this.memberLv, r6.memberLv) == false) goto L39;
        if (Internal.equals(this.app, r6.app) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.taskID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.subType;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.desc.hashCode()) * 37;
        Long r12 = this.goal;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.reward;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.title.hashCode()) * 37;
        String r18 = this.modifier;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.createdAt;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.updatedAt;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.familyLv;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.country;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.memberLv;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.app;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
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
    L53:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.taskID = this.taskID;
        r0.type = this.type.intValue();
        r0.subType = this.subType.intValue();
        r0.desc = Internal.copyOf(this.desc);
        r0.goal = this.goal.longValue();
        r0.reward = this.reward.longValue();
        r0.title = Internal.copyOf(this.title);
        r0.modifier = this.modifier;
        r0.createdAt = this.createdAt.longValue();
        r0.updatedAt = this.updatedAt.longValue();
        r0.familyLv = this.familyLv.longValue();
        r0.country = this.country;
        r0.memberLv = this.memberLv.intValue();
        r0.app = this.app;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
