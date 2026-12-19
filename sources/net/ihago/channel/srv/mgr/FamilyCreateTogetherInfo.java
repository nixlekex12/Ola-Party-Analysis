package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilyCreateTogetherInfo extends AndroidMessage<FamilyCreateTogetherInfo, Builder> {
    public static final ProtoAdapter<FamilyCreateTogetherInfo> ADAPTER = null;
    public static final Parcelable.Creator<FamilyCreateTogetherInfo> CREATOR = null;
    public static final Long DEFAULT_CANCEL_FREEZE_SEC = null;
    public static final Long DEFAULT_CO_FOUNDERS_COUNT = null;
    public static final Long DEFAULT_DURATION_SEC = null;
    public static final Integer DEFAULT_FIRST_TYPE = null;
    public static final String DEFAULT_ID = "";
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_REMAIN_SEC = null;
    public static final Integer DEFAULT_SECOND_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<UserInfo> acceptors;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long cancel_freeze_sec;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long co_founders_count;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 5)
    public final UserInfo creator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long duration_sec;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer first_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long remain_sec;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer second_type;

    public static final class Builder extends Message.Builder<FamilyCreateTogetherInfo, Builder> {
        public List<UserInfo> acceptors;
        public long cancel_freeze_sec;
        public long co_founders_count;
        public UserInfo creator;
        public long duration_sec;
        public int first_type;
        public String id;
        public String name;
        public long remain_sec;
        public int second_type;

        public Builder() {
            this.acceptors = Internal.newMutableList();
        }

        public Builder acceptors(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.acceptors = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilyCreateTogetherInfo build() {
            return new FamilyCreateTogetherInfo(this.id, this.name, Long.valueOf(this.duration_sec), Long.valueOf(this.remain_sec), this.creator, Long.valueOf(this.co_founders_count), this.acceptors, Long.valueOf(this.cancel_freeze_sec), Integer.valueOf(this.first_type), Integer.valueOf(this.second_type), super.buildUnknownFields());
        }

        public Builder cancel_freeze_sec(Long r3) {
            this.cancel_freeze_sec = r3.longValue();
            return this;
        }

        public Builder co_founders_count(Long r3) {
            this.co_founders_count = r3.longValue();
            return this;
        }

        public Builder creator(UserInfo r1) {
            this.creator = r1;
            return this;
        }

        public Builder duration_sec(Long r3) {
            this.duration_sec = r3.longValue();
            return this;
        }

        public Builder first_type(Integer r1) {
            this.first_type = r1.intValue();
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder remain_sec(Long r3) {
            this.remain_sec = r3.longValue();
            return this;
        }

        public Builder second_type(Integer r1) {
            this.second_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyCreateTogetherInfo> r0 = ProtoAdapter.newMessageAdapter(FamilyCreateTogetherInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DURATION_SEC = 0L;
        DEFAULT_REMAIN_SEC = 0L;
        DEFAULT_CO_FOUNDERS_COUNT = 0L;
        DEFAULT_CANCEL_FREEZE_SEC = 0L;
        DEFAULT_FIRST_TYPE = 0;
        DEFAULT_SECOND_TYPE = 0;
    }

    public FamilyCreateTogetherInfo(String r13, String r14, Long r15, Long r16, UserInfo r17, Long r18, List<UserInfo> r19, Long r20, Integer r21, Integer r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public FamilyCreateTogetherInfo(String r2, String r3, Long r4, Long r5, UserInfo r6, Long r7, List<UserInfo> r8, Long r9, Integer r10, Integer r11, ByteString r12) {
        super(ADAPTER, r12);
        this.id = r2;
        this.name = r3;
        this.duration_sec = r4;
        this.remain_sec = r5;
        this.creator = r6;
        this.co_founders_count = r7;
        this.acceptors = Internal.immutableCopyOf("acceptors", r8);
        this.cancel_freeze_sec = r9;
        this.first_type = r10;
        this.second_type = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyCreateTogetherInfo) == true) goto L8;
        return false;
    L8:
        FamilyCreateTogetherInfo r6 = (FamilyCreateTogetherInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L31;
        if (Internal.equals(this.name, r6.name) == false) goto L31;
        if (Internal.equals(this.duration_sec, r6.duration_sec) == false) goto L31;
        if (Internal.equals(this.remain_sec, r6.remain_sec) == false) goto L31;
        if (Internal.equals(this.creator, r6.creator) == false) goto L31;
        if (Internal.equals(this.co_founders_count, r6.co_founders_count) == false) goto L31;
        if (this.acceptors.equals(r6.acceptors) == false) goto L31;
        if (Internal.equals(this.cancel_freeze_sec, r6.cancel_freeze_sec) == false) goto L31;
        if (Internal.equals(this.first_type, r6.first_type) == false) goto L31;
        if (Internal.equals(this.second_type, r6.second_type) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.duration_sec;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.remain_sec;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        UserInfo r15 = this.creator;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.co_founders_count;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.acceptors.hashCode()) * 37;
        Long r21 = this.cancel_freeze_sec;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.first_type;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.second_type;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id;
        r0.name = this.name;
        r0.duration_sec = this.duration_sec.longValue();
        r0.remain_sec = this.remain_sec.longValue();
        r0.creator = this.creator;
        r0.co_founders_count = this.co_founders_count.longValue();
        r0.acceptors = Internal.copyOf(this.acceptors);
        r0.cancel_freeze_sec = this.cancel_freeze_sec.longValue();
        r0.first_type = this.first_type.intValue();
        r0.second_type = this.second_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
