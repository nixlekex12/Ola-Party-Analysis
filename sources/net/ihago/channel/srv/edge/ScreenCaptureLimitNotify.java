package net.ihago.channel.srv.edge;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ScreenCaptureLimitNotify extends AndroidMessage<ScreenCaptureLimitNotify, Builder> {
    public static final ProtoAdapter<ScreenCaptureLimitNotify> ADAPTER = null;
    public static final Parcelable.Creator<ScreenCaptureLimitNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Map<Long, Boolean> limit_infos;

    public static final class Builder extends Message.Builder<ScreenCaptureLimitNotify, Builder> {
        public Map<Long, Boolean> limit_infos;

        public Builder() {
            this.limit_infos = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ScreenCaptureLimitNotify build() {
            return new ScreenCaptureLimitNotify(this.limit_infos, super.buildUnknownFields());
        }

        public Builder limit_infos(Map<Long, Boolean> r1) {
            Internal.checkElementsNotNull(r1);
            this.limit_infos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ScreenCaptureLimitNotify> r0 = ProtoAdapter.newMessageAdapter(ScreenCaptureLimitNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ScreenCaptureLimitNotify(Map<Long, Boolean> r2) {
        this(r2, ByteString.EMPTY);
    }

    public ScreenCaptureLimitNotify(Map<Long, Boolean> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.limit_infos = Internal.immutableCopyOf("limit_infos", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ScreenCaptureLimitNotify) == true) goto L8;
        return false;
    L8:
        ScreenCaptureLimitNotify r6 = (ScreenCaptureLimitNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.limit_infos.equals(r6.limit_infos) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.limit_infos.hashCode();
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
        r0.limit_infos = Internal.copyOf(this.limit_infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
