package net.ihago.omega.api.socialmedia;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetVideoConfigRes extends AndroidMessage<GetVideoConfigRes, Builder> {
    public static final ProtoAdapter<GetVideoConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetVideoConfigRes> CREATOR = null;
    public static final BeautyLevelEnum DEFAULT_BEAUTY = null;
    public static final String DEFAULT_TRANSCODE_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _beauty_value;

    @WireField(adapter = "net.ihago.omega.api.socialmedia.BeautyLevelEnum#ADAPTER", tag = 10)
    public final BeautyLevelEnum beauty;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String transcode_id;

    public static final class Builder extends Message.Builder<GetVideoConfigRes, Builder> {
        private int _beauty_value;
        public BeautyLevelEnum beauty;
        public Result result;
        public String transcode_id;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._beauty_value = r1;
            return r1;
        }

        public Builder beauty(BeautyLevelEnum r2) {
            this.beauty = r2;
            if (r2 == BeautyLevelEnum.UNRECOGNIZED) goto L5;
            this._beauty_value = r2.getValue();
        L5:
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetVideoConfigRes build() {
            return new GetVideoConfigRes(this.result, this.beauty, this._beauty_value, this.transcode_id, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder transcode_id(String r1) {
            this.transcode_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetVideoConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetVideoConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BEAUTY = BeautyLevelEnum.BEAUTY_NORMAL;
    }

    public GetVideoConfigRes(Result r7, BeautyLevelEnum r8, int r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetVideoConfigRes(Result r2, BeautyLevelEnum r3, int r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_BEAUTY.getValue();
        this.result = r2;
        this.beauty = r3;
        this._beauty_value = r4;
        this.transcode_id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetVideoConfigRes) == true) goto L8;
        return false;
    L8:
        GetVideoConfigRes r6 = (GetVideoConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.beauty, r6.beauty) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._beauty_value), Integer.valueOf(r6._beauty_value)) == false) goto L19;
        if (Internal.equals(this.transcode_id, r6.transcode_id) == false) goto L19;
        return true;
    }

    public final int getBeautyValue() {
        return this._beauty_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        BeautyLevelEnum r6 = this.beauty;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._beauty_value) * 37;
        String r9 = this.transcode_id;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.beauty = this.beauty;
        Builder.access$002(r0, this._beauty_value);
        r0.transcode_id = this.transcode_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
