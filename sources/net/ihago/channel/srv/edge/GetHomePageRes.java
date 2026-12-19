package net.ihago.channel.srv.edge;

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
public final class GetHomePageRes extends AndroidMessage<GetHomePageRes, Builder> {
    public static final ProtoAdapter<GetHomePageRes> ADAPTER = null;
    public static final Parcelable.Creator<GetHomePageRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.channel.srv.edge.TodayActive#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<TodayActive> today_actives;

    public static final class Builder extends Message.Builder<GetHomePageRes, Builder> {
        public Result result;
        public List<TodayActive> today_actives;

        public Builder() {
            this.today_actives = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetHomePageRes build() {
            return new GetHomePageRes(this.result, this.today_actives, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder today_actives(List<TodayActive> r1) {
            Internal.checkElementsNotNull(r1);
            this.today_actives = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetHomePageRes> r0 = ProtoAdapter.newMessageAdapter(GetHomePageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetHomePageRes(Result r2, List<TodayActive> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetHomePageRes(Result r2, List<TodayActive> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.today_actives = Internal.immutableCopyOf("today_actives", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetHomePageRes) == true) goto L8;
        return false;
    L8:
        GetHomePageRes r6 = (GetHomePageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.today_actives.equals(r6.today_actives) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.today_actives.hashCode();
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
        r0.today_actives = Internal.copyOf(this.today_actives);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
