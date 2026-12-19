package net.ihago.ymicro.srv.cpadvanced;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SignTaskDetail extends AndroidMessage<SignTaskDetail, Builder> {
    public static final ProtoAdapter<SignTaskDetail> ADAPTER = null;
    public static final Parcelable.Creator<SignTaskDetail> CREATOR = null;
    public static final Integer DEFAULT_CURRENT_LEVEL = null;
    public static final Long DEFAULT_FIRST_GET_TIME = null;
    public static final String DEFAULT_SIGN_NAME = "";
    public static final Long DEFAULT_SIGN_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer current_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long first_get_time;

    @WireField(adapter = "net.ihago.ymicro.srv.cpadvanced.LevelSignTaskDetail#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<LevelSignTaskDetail> level_sign_task_detail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String sign_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long sign_type;

    public static final class Builder extends Message.Builder<SignTaskDetail, Builder> {
        public int current_level;
        public long first_get_time;
        public List<LevelSignTaskDetail> level_sign_task_detail;
        public String sign_name;
        public long sign_type;

        public Builder() {
            this.level_sign_task_detail = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SignTaskDetail build() {
            return new SignTaskDetail(this.sign_name, Integer.valueOf(this.current_level), Long.valueOf(this.first_get_time), Long.valueOf(this.sign_type), this.level_sign_task_detail, super.buildUnknownFields());
        }

        public Builder current_level(Integer r1) {
            this.current_level = r1.intValue();
            return this;
        }

        public Builder first_get_time(Long r3) {
            this.first_get_time = r3.longValue();
            return this;
        }

        public Builder level_sign_task_detail(List<LevelSignTaskDetail> r1) {
            Internal.checkElementsNotNull(r1);
            this.level_sign_task_detail = r1;
            return this;
        }

        public Builder sign_name(String r1) {
            this.sign_name = r1;
            return this;
        }

        public Builder sign_type(Long r3) {
            this.sign_type = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SignTaskDetail> r0 = ProtoAdapter.newMessageAdapter(SignTaskDetail.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CURRENT_LEVEL = 0;
        DEFAULT_FIRST_GET_TIME = 0L;
        DEFAULT_SIGN_TYPE = 0L;
    }

    public SignTaskDetail(String r8, Integer r9, Long r10, Long r11, List<LevelSignTaskDetail> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public SignTaskDetail(String r2, Integer r3, Long r4, Long r5, List<LevelSignTaskDetail> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.sign_name = r2;
        this.current_level = r3;
        this.first_get_time = r4;
        this.sign_type = r5;
        this.level_sign_task_detail = Internal.immutableCopyOf("level_sign_task_detail", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SignTaskDetail) == true) goto L8;
        return false;
    L8:
        SignTaskDetail r6 = (SignTaskDetail) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.sign_name, r6.sign_name) == false) goto L21;
        if (Internal.equals(this.current_level, r6.current_level) == false) goto L21;
        if (Internal.equals(this.first_get_time, r6.first_get_time) == false) goto L21;
        if (Internal.equals(this.sign_type, r6.sign_type) == false) goto L21;
        if (this.level_sign_task_detail.equals(r6.level_sign_task_detail) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.sign_name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.current_level;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.first_get_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.sign_type;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.level_sign_task_detail.hashCode();
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sign_name = this.sign_name;
        r0.current_level = this.current_level.intValue();
        r0.first_get_time = this.first_get_time.longValue();
        r0.sign_type = this.sign_type.longValue();
        r0.level_sign_task_detail = Internal.copyOf(this.level_sign_task_detail);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
