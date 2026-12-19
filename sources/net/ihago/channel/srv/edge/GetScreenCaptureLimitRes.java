package net.ihago.channel.srv.edge;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetScreenCaptureLimitRes extends AndroidMessage<GetScreenCaptureLimitRes, Builder> {
    public static final ProtoAdapter<GetScreenCaptureLimitRes> ADAPTER = null;
    public static final Parcelable.Creator<GetScreenCaptureLimitRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_SCREEN_CAPTURE_WHITELIST = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_screen_capture_whitelist;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Map<Long, Boolean> limit_infos;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetScreenCaptureLimitRes, Builder> {
        public boolean is_screen_capture_whitelist;
        public Map<Long, Boolean> limit_infos;
        public Result result;

        public Builder() {
            this.limit_infos = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetScreenCaptureLimitRes build() {
            return new GetScreenCaptureLimitRes(this.result, this.limit_infos, Boolean.valueOf(this.is_screen_capture_whitelist), super.buildUnknownFields());
        }

        public Builder is_screen_capture_whitelist(Boolean r1) {
            this.is_screen_capture_whitelist = r1.booleanValue();
            return this;
        }

        public Builder limit_infos(Map<Long, Boolean> r1) {
            Internal.checkElementsNotNull(r1);
            this.limit_infos = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetScreenCaptureLimitRes> r0 = ProtoAdapter.newMessageAdapter(GetScreenCaptureLimitRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_SCREEN_CAPTURE_WHITELIST = Boolean.FALSE;
    }

    public GetScreenCaptureLimitRes(Result r2, Map<Long, Boolean> r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetScreenCaptureLimitRes(Result r2, Map<Long, Boolean> r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.limit_infos = Internal.immutableCopyOf("limit_infos", r3);
        this.is_screen_capture_whitelist = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetScreenCaptureLimitRes) == true) goto L8;
        return false;
    L8:
        GetScreenCaptureLimitRes r6 = (GetScreenCaptureLimitRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.limit_infos.equals(r6.limit_infos) == false) goto L17;
        if (Internal.equals(this.is_screen_capture_whitelist, r6.is_screen_capture_whitelist) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.limit_infos.hashCode()) * 37;
        Boolean r6 = this.is_screen_capture_whitelist;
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
        r0.result = this.result;
        r0.limit_infos = Internal.copyOf(this.limit_infos);
        r0.is_screen_capture_whitelist = this.is_screen_capture_whitelist.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
