package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ForceRestartCalculatorReq extends AndroidMessage<ForceRestartCalculatorReq, Builder> {
    public static final ProtoAdapter<ForceRestartCalculatorReq> ADAPTER = null;
    public static final Parcelable.Creator<ForceRestartCalculatorReq> CREATOR = null;
    public static final String DEFAULT_ACCESS_TOKEN = "";
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_OPEN_UID = null;
    public static final Integer DEFAULT_PLAY_TYPE = null;
    public static final String DEFAULT_SVR_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String access_token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 4)
    public final List<Integer> game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long open_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer play_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String svr_name;

    public static final class Builder extends Message.Builder<ForceRestartCalculatorReq, Builder> {
        public String access_token;
        public String cid;
        public List<Integer> game_id;
        public long open_uid;
        public int play_type;
        public String svr_name;

        public Builder() {
            this.game_id = Internal.newMutableList();
        }

        public Builder access_token(String r1) {
            this.access_token = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ForceRestartCalculatorReq build() {
            return new ForceRestartCalculatorReq(this.cid, Long.valueOf(this.open_uid), Integer.valueOf(this.play_type), this.game_id, this.access_token, this.svr_name, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder game_id(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_id = r1;
            return this;
        }

        public Builder open_uid(Long r3) {
            this.open_uid = r3.longValue();
            return this;
        }

        public Builder play_type(Integer r1) {
            this.play_type = r1.intValue();
            return this;
        }

        public Builder svr_name(String r1) {
            this.svr_name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ForceRestartCalculatorReq> r0 = ProtoAdapter.newMessageAdapter(ForceRestartCalculatorReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPEN_UID = 0L;
        DEFAULT_PLAY_TYPE = 0;
    }

    public ForceRestartCalculatorReq(String r9, Long r10, Integer r11, List<Integer> r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ForceRestartCalculatorReq(String r2, Long r3, Integer r4, List<Integer> r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.cid = r2;
        this.open_uid = r3;
        this.play_type = r4;
        this.game_id = Internal.immutableCopyOf("game_id", r5);
        this.access_token = r6;
        this.svr_name = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ForceRestartCalculatorReq) == true) goto L8;
        return false;
    L8:
        ForceRestartCalculatorReq r6 = (ForceRestartCalculatorReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.open_uid, r6.open_uid) == false) goto L23;
        if (Internal.equals(this.play_type, r6.play_type) == false) goto L23;
        if (this.game_id.equals(r6.game_id) == false) goto L23;
        if (Internal.equals(this.access_token, r6.access_token) == false) goto L23;
        if (Internal.equals(this.svr_name, r6.svr_name) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.open_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.play_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.game_id.hashCode()) * 37;
        String r12 = this.access_token;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.svr_name;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cid = this.cid;
        r0.open_uid = this.open_uid.longValue();
        r0.play_type = this.play_type.intValue();
        r0.game_id = Internal.copyOf(this.game_id);
        r0.access_token = this.access_token;
        r0.svr_name = this.svr_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
