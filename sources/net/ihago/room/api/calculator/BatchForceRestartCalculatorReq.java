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
public final class BatchForceRestartCalculatorReq extends AndroidMessage<BatchForceRestartCalculatorReq, Builder> {
    public static final ProtoAdapter<BatchForceRestartCalculatorReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchForceRestartCalculatorReq> CREATOR = null;
    public static final String DEFAULT_ACCESS_TOKEN = "";
    public static final String DEFAULT_SVR_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String access_token;

    @WireField(adapter = "net.ihago.room.api.calculator.ForceRestartCalculator#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ForceRestartCalculator> info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String svr_name;

    public static final class Builder extends Message.Builder<BatchForceRestartCalculatorReq, Builder> {
        public String access_token;
        public List<ForceRestartCalculator> info;
        public String svr_name;

        public Builder() {
            this.info = Internal.newMutableList();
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
        public BatchForceRestartCalculatorReq build() {
            return new BatchForceRestartCalculatorReq(this.access_token, this.info, this.svr_name, super.buildUnknownFields());
        }

        public Builder info(List<ForceRestartCalculator> r1) {
            Internal.checkElementsNotNull(r1);
            this.info = r1;
            return this;
        }

        public Builder svr_name(String r1) {
            this.svr_name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchForceRestartCalculatorReq> r0 = ProtoAdapter.newMessageAdapter(BatchForceRestartCalculatorReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchForceRestartCalculatorReq(String r2, List<ForceRestartCalculator> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BatchForceRestartCalculatorReq(String r2, List<ForceRestartCalculator> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.access_token = r2;
        this.info = Internal.immutableCopyOf("info", r3);
        this.svr_name = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchForceRestartCalculatorReq) == true) goto L8;
        return false;
    L8:
        BatchForceRestartCalculatorReq r6 = (BatchForceRestartCalculatorReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.access_token, r6.access_token) == false) goto L17;
        if (this.info.equals(r6.info) == false) goto L17;
        if (Internal.equals(this.svr_name, r6.svr_name) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.access_token;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.info.hashCode()) * 37;
        String r6 = this.svr_name;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.access_token = this.access_token;
        r0.info = Internal.copyOf(this.info);
        r0.svr_name = this.svr_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
