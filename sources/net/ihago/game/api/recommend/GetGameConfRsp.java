package net.ihago.game.api.recommend;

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
public final class GetGameConfRsp extends AndroidMessage<GetGameConfRsp, Builder> {
    public static final ProtoAdapter<GetGameConfRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetGameConfRsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.game.api.recommend.GetGameConfRsp$Option#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<Option> options;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetGameConfRsp, Builder> {
        public List<Option> options;
        public Result result;

        public Builder() {
            this.options = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameConfRsp build() {
            return new GetGameConfRsp(this.result, this.options, super.buildUnknownFields());
        }

        public Builder options(List<Option> r1) {
            Internal.checkElementsNotNull(r1);
            this.options = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    public static final class Option extends AndroidMessage<Option, Builder> {
        public static final ProtoAdapter<Option> ADAPTER = null;
        public static final Parcelable.Creator<Option> CREATOR = null;
        public static final String DEFAULT_GAME_ID = "";
        public static final Integer DEFAULT_THRESHOLD = null;
        public static final Boolean DEFAULT_TRIGGER_WHEN_EXIST = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String game_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 2)
        public final Integer threshold;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
        public final Boolean trigger_when_exist;

        public static final class Builder extends Message.Builder<Option, Builder> {
            public String game_id;
            public int threshold;
            public boolean trigger_when_exist;

            public Builder() {
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public Option build() {
                return new Option(this.game_id, Integer.valueOf(this.threshold), Boolean.valueOf(this.trigger_when_exist), super.buildUnknownFields());
            }

            public Builder game_id(String r1) {
                this.game_id = r1;
                return this;
            }

            public Builder threshold(Integer r1) {
                this.threshold = r1.intValue();
                return this;
            }

            public Builder trigger_when_exist(Boolean r1) {
                this.trigger_when_exist = r1.booleanValue();
                return this;
            }
        }

        static {
            ProtoAdapter<Option> r0 = ProtoAdapter.newMessageAdapter(Option.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_THRESHOLD = 0;
            DEFAULT_TRIGGER_WHEN_EXIST = Boolean.FALSE;
        }

        public Option(String r2, Integer r3, Boolean r4) {
            this(r2, r3, r4, ByteString.EMPTY);
        }

        public Option(String r2, Integer r3, Boolean r4, ByteString r5) {
            super(ADAPTER, r5);
            this.game_id = r2;
            this.threshold = r3;
            this.trigger_when_exist = r4;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof Option) == true) goto L8;
            return false;
        L8:
            Option r6 = (Option) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L17:
            return false;
        L11:
            if (Internal.equals(this.game_id, r6.game_id) == false) goto L17;
            if (Internal.equals(this.threshold, r6.threshold) == false) goto L17;
            if (Internal.equals(this.trigger_when_exist, r6.trigger_when_exist) == false) goto L17;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L17;
            int r1 = unknownFields().hashCode() * 37;
            String r2 = this.game_id;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            Integer r6 = this.threshold;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            Boolean r9 = this.trigger_when_exist;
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
            r0.game_id = this.game_id;
            r0.threshold = this.threshold.intValue();
            r0.trigger_when_exist = this.trigger_when_exist.booleanValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<GetGameConfRsp> r0 = ProtoAdapter.newMessageAdapter(GetGameConfRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGameConfRsp(Result r2, List<Option> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetGameConfRsp(Result r2, List<Option> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.options = Internal.immutableCopyOf("options", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameConfRsp) == true) goto L8;
        return false;
    L8:
        GetGameConfRsp r6 = (GetGameConfRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.options.equals(r6.options) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.options.hashCode();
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
        r0.options = Internal.copyOf(this.options);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
