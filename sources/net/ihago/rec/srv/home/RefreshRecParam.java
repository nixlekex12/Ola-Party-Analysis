package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RefreshRecParam extends AndroidMessage<RefreshRecParam, Builder> {
    public static final ProtoAdapter<RefreshRecParam> ADAPTER = null;
    public static final Parcelable.Creator<RefreshRecParam> CREATOR = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, Integer> GameClickTimes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final Map<String, Integer> GameShowTimes;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<RefreshRecParam, Builder> {
        public Map<String, Integer> GameClickTimes;
        public Map<String, Integer> GameShowTimes;

        public Builder() {
            this.GameShowTimes = Internal.newMutableMap();
            this.GameClickTimes = Internal.newMutableMap();
        }

        public Builder GameClickTimes(Map<String, Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.GameClickTimes = r1;
            return this;
        }

        public Builder GameShowTimes(Map<String, Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.GameShowTimes = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RefreshRecParam build() {
            return new RefreshRecParam(this.GameShowTimes, this.GameClickTimes, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<RefreshRecParam> r0 = ProtoAdapter.newMessageAdapter(RefreshRecParam.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RefreshRecParam(Map<String, Integer> r2, Map<String, Integer> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RefreshRecParam(Map<String, Integer> r2, Map<String, Integer> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.GameShowTimes = Internal.immutableCopyOf("GameShowTimes", r2);
        this.GameClickTimes = Internal.immutableCopyOf("GameClickTimes", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RefreshRecParam) == true) goto L8;
        return false;
    L8:
        RefreshRecParam r6 = (RefreshRecParam) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.GameShowTimes.equals(r6.GameShowTimes) == false) goto L15;
        if (this.GameClickTimes.equals(r6.GameClickTimes) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (((unknownFields().hashCode() * 37) + this.GameShowTimes.hashCode()) * 37) + this.GameClickTimes.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.GameShowTimes = Internal.copyOf(this.GameShowTimes);
        r0.GameClickTimes = Internal.copyOf(this.GameClickTimes);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
