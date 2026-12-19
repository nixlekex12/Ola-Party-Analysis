package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InitChannelsReq extends AndroidMessage<InitChannelsReq, Builder> {
    public static final ProtoAdapter<InitChannelsReq> ADAPTER = null;
    public static final Parcelable.Creator<InitChannelsReq> CREATOR = null;
    public static final Integer DEFAULT_AGE = null;
    public static final String DEFAULT_CHANNEL = "";
    public static final Long DEFAULT_FIRST_USE_TIME = null;
    public static final Boolean DEFAULT_IS_REVIEWER = null;
    public static final Boolean DEFAULT_JOIN = null;
    public static final String DEFAULT_REGION = "";
    public static final Integer DEFAULT_SEX = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 3)
    public final Integer age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final Map<String, String> context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long first_use_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean is_reviewer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean join;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String region;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 2)
    public final Integer sex;

    public static final class Builder extends Message.Builder<InitChannelsReq, Builder> {
        public int age;
        public String channel;
        public Map<String, String> context;
        public long first_use_time;
        public boolean is_reviewer;
        public boolean join;
        public String region;
        public int sex;

        public Builder() {
            this.context = Internal.newMutableMap();
        }

        public Builder age(Integer r1) {
            this.age = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InitChannelsReq build() {
            return new InitChannelsReq(this.context, Integer.valueOf(this.sex), Integer.valueOf(this.age), this.region, Boolean.valueOf(this.join), Boolean.valueOf(this.is_reviewer), Long.valueOf(this.first_use_time), this.channel, super.buildUnknownFields());
        }

        public Builder channel(String r1) {
            this.channel = r1;
            return this;
        }

        public Builder context(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.context = r1;
            return this;
        }

        public Builder first_use_time(Long r3) {
            this.first_use_time = r3.longValue();
            return this;
        }

        public Builder is_reviewer(Boolean r1) {
            this.is_reviewer = r1.booleanValue();
            return this;
        }

        public Builder join(Boolean r1) {
            this.join = r1.booleanValue();
            return this;
        }

        public Builder region(String r1) {
            this.region = r1;
            return this;
        }

        public Builder sex(Integer r1) {
            this.sex = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<InitChannelsReq> r0 = ProtoAdapter.newMessageAdapter(InitChannelsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEX = 0;
        DEFAULT_AGE = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_JOIN = r1;
        DEFAULT_IS_REVIEWER = r1;
        DEFAULT_FIRST_USE_TIME = 0L;
    }

    public InitChannelsReq(Map<String, String> r11, Integer r12, Integer r13, String r14, Boolean r15, Boolean r16, Long r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public InitChannelsReq(Map<String, String> r2, Integer r3, Integer r4, String r5, Boolean r6, Boolean r7, Long r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.context = Internal.immutableCopyOf("context", r2);
        this.sex = r3;
        this.age = r4;
        this.region = r5;
        this.join = r6;
        this.is_reviewer = r7;
        this.first_use_time = r8;
        this.channel = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InitChannelsReq) == true) goto L8;
        return false;
    L8:
        InitChannelsReq r6 = (InitChannelsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (this.context.equals(r6.context) == false) goto L27;
        if (Internal.equals(this.sex, r6.sex) == false) goto L27;
        if (Internal.equals(this.age, r6.age) == false) goto L27;
        if (Internal.equals(this.region, r6.region) == false) goto L27;
        if (Internal.equals(this.join, r6.join) == false) goto L27;
        if (Internal.equals(this.is_reviewer, r6.is_reviewer) == false) goto L27;
        if (Internal.equals(this.first_use_time, r6.first_use_time) == false) goto L27;
        if (Internal.equals(this.channel, r6.channel) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = ((unknownFields().hashCode() * 37) + this.context.hashCode()) * 37;
        Integer r2 = this.sex;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.age;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.region;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.join;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_reviewer;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.first_use_time;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.channel;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.context = Internal.copyOf(this.context);
        r0.sex = this.sex.intValue();
        r0.age = this.age.intValue();
        r0.region = this.region;
        r0.join = this.join.booleanValue();
        r0.is_reviewer = this.is_reviewer.booleanValue();
        r0.first_use_time = this.first_use_time.longValue();
        r0.channel = this.channel;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
