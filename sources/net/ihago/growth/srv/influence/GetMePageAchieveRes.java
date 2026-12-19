package net.ihago.growth.srv.influence;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMePageAchieveRes extends AndroidMessage<GetMePageAchieveRes, Builder> {
    public static final ProtoAdapter<GetMePageAchieveRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMePageAchieveRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.growth.srv.influence.CAchieveInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<CAchieveInfo> achieve_infos;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetMePageAchieveRes, Builder> {
        public List<CAchieveInfo> achieve_infos;
        public Result result;

        public Builder() {
            this.achieve_infos = Internal.newMutableList();
        }

        public Builder achieve_infos(List<CAchieveInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.achieve_infos = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMePageAchieveRes build() {
            return new GetMePageAchieveRes(this.result, this.achieve_infos, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMePageAchieveRes> r0 = ProtoAdapter.newMessageAdapter(GetMePageAchieveRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetMePageAchieveRes(Result r2, List<CAchieveInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetMePageAchieveRes(Result r2, List<CAchieveInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.achieve_infos = Internal.immutableCopyOf("achieve_infos", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMePageAchieveRes) == true) goto L8;
        return false;
    L8:
        GetMePageAchieveRes r6 = (GetMePageAchieveRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.achieve_infos.equals(r6.achieve_infos) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.achieve_infos.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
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
        r0.achieve_infos = Internal.copyOf(this.achieve_infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
