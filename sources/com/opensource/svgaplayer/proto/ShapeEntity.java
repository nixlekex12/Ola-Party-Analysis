package com.opensource.svgaplayer.proto;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class ShapeEntity extends AndroidMessage<ShapeEntity, Builder> {
    public static final ProtoAdapter<ShapeEntity> ADAPTER = null;
    public static final Parcelable.Creator<ShapeEntity> CREATOR = null;
    public static final ShapeType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$EllipseArgs#ADAPTER", returnDefaultValue = false, tag = 4)
    public final EllipseArgs ellipse;

    @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$RectArgs#ADAPTER", returnDefaultValue = false, tag = 3)
    public final RectArgs rect;

    @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeArgs#ADAPTER", returnDefaultValue = false, tag = 2)
    public final ShapeArgs shape;

    @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle#ADAPTER", returnDefaultValue = false, tag = 10)
    public final ShapeStyle styles;

    @WireField(adapter = "com.opensource.svgaplayer.proto.Transform#ADAPTER", returnDefaultValue = false, tag = 11)
    public final Transform transform;

    @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeType#ADAPTER", returnDefaultValue = false, tag = 1)
    public final ShapeType type;

    public static final class Builder extends Message.Builder<ShapeEntity, Builder> {
        private int _type_value;
        public EllipseArgs ellipse;
        public RectArgs rect;
        public ShapeArgs shape;
        public ShapeStyle styles;
        public Transform transform;
        public ShapeType type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public ShapeEntity build() {
            return new ShapeEntity(this.type, this._type_value, this.styles, this.transform, this.shape, this.rect, this.ellipse, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder ellipse(EllipseArgs r1) {
            this.ellipse = r1;
            this.shape = null;
            this.rect = null;
            return this;
        }

        public Builder rect(RectArgs r1) {
            this.rect = r1;
            this.shape = null;
            this.ellipse = null;
            return this;
        }

        public Builder shape(ShapeArgs r1) {
            this.shape = r1;
            this.rect = null;
            this.ellipse = null;
            return this;
        }

        public Builder styles(ShapeStyle r1) {
            this.styles = r1;
            return this;
        }

        public Builder transform(Transform r1) {
            this.transform = r1;
            return this;
        }

        public Builder type(ShapeType r1) {
            this.type = r1;
            return this;
        }
    }

    public static final class EllipseArgs extends AndroidMessage<EllipseArgs, Builder> {
        public static final ProtoAdapter<EllipseArgs> ADAPTER = null;
        public static final Parcelable.Creator<EllipseArgs> CREATOR = null;
        public static final Float DEFAULT_RADIUSX = null;
        public static final Float DEFAULT_RADIUSY = null;
        public static final Float DEFAULT_X = null;
        public static final Float DEFAULT_Y = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 3)
        public final Float radiusX;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 4)
        public final Float radiusY;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 1)
        public final Float x;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 2)
        public final Float y;

        public static final class Builder extends Message.Builder<EllipseArgs, Builder> {
            public float radiusX;
            public float radiusY;
            public float x;
            public float y;

            public Builder() {
            }

            @Override // com.squareup.wire.Message.Builder
            public EllipseArgs build() {
                return new EllipseArgs(Float.valueOf(this.x), Float.valueOf(this.y), Float.valueOf(this.radiusX), Float.valueOf(this.radiusY), super.buildUnknownFields());
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            public Builder radiusX(Float r1) {
                this.radiusX = r1.floatValue();
                return this;
            }

            public Builder radiusY(Float r1) {
                this.radiusY = r1.floatValue();
                return this;
            }

            public Builder x(Float r1) {
                this.x = r1.floatValue();
                return this;
            }

            public Builder y(Float r1) {
                this.y = r1.floatValue();
                return this;
            }
        }

        static {
            ProtoAdapter<EllipseArgs> r0 = ProtoAdapter.newMessageAdapter(EllipseArgs.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            Float r1 = Float.valueOf(0.0f);
            DEFAULT_X = r1;
            DEFAULT_Y = r1;
            DEFAULT_RADIUSX = r1;
            DEFAULT_RADIUSY = r1;
        }

        public EllipseArgs(Float r7, Float r8, Float r9, Float r10) {
            this(r7, r8, r9, r10, ByteString.EMPTY);
        }

        public EllipseArgs(Float r2, Float r3, Float r4, Float r5, ByteString r6) {
            super(ADAPTER, r6);
            this.x = r2;
            this.y = r3;
            this.radiusX = r4;
            this.radiusY = r5;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof EllipseArgs) == true) goto L8;
            return false;
        L8:
            EllipseArgs r6 = (EllipseArgs) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L19:
            return false;
        L11:
            if (Internal.equals(this.x, r6.x) == false) goto L19;
            if (Internal.equals(this.y, r6.y) == false) goto L19;
            if (Internal.equals(this.radiusX, r6.radiusX) == false) goto L19;
            if (Internal.equals(this.radiusY, r6.radiusY) == false) goto L19;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L21;
            int r1 = unknownFields().hashCode() * 37;
            Float r2 = this.x;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            Float r6 = this.y;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            Float r9 = this.radiusX;
            if (r9 == null) goto L15;
            int r10 = r9.hashCode();
        L16:
            int r11 = (r8 + r10) * 37;
            Float r12 = this.radiusY;
            if (r12 == null) goto L19;
            r3 = r12.hashCode();
        L19:
            int r13 = r11 + r3;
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
        public Builder newBuilder() {
            Builder r0 = new Builder();
            r0.x = this.x.floatValue();
            r0.y = this.y.floatValue();
            r0.radiusX = this.radiusX.floatValue();
            r0.radiusY = this.radiusY.floatValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }

        @Override // com.squareup.wire.Message
        public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
            return newBuilder();
        }
    }

    public static final class RectArgs extends AndroidMessage<RectArgs, Builder> {
        public static final ProtoAdapter<RectArgs> ADAPTER = null;
        public static final Parcelable.Creator<RectArgs> CREATOR = null;
        public static final Float DEFAULT_CORNERRADIUS = null;
        public static final Float DEFAULT_HEIGHT = null;
        public static final Float DEFAULT_WIDTH = null;
        public static final Float DEFAULT_X = null;
        public static final Float DEFAULT_Y = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 5)
        public final Float cornerRadius;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 4)
        public final Float height;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 3)
        public final Float width;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 1)
        public final Float x;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 2)
        public final Float y;

        public static final class Builder extends Message.Builder<RectArgs, Builder> {
            public float cornerRadius;
            public float height;
            public float width;
            public float x;
            public float y;

            public Builder() {
            }

            @Override // com.squareup.wire.Message.Builder
            public RectArgs build() {
                return new RectArgs(Float.valueOf(this.x), Float.valueOf(this.y), Float.valueOf(this.width), Float.valueOf(this.height), Float.valueOf(this.cornerRadius), super.buildUnknownFields());
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            public Builder cornerRadius(Float r1) {
                this.cornerRadius = r1.floatValue();
                return this;
            }

            public Builder height(Float r1) {
                this.height = r1.floatValue();
                return this;
            }

            public Builder width(Float r1) {
                this.width = r1.floatValue();
                return this;
            }

            public Builder x(Float r1) {
                this.x = r1.floatValue();
                return this;
            }

            public Builder y(Float r1) {
                this.y = r1.floatValue();
                return this;
            }
        }

        static {
            ProtoAdapter<RectArgs> r0 = ProtoAdapter.newMessageAdapter(RectArgs.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            Float r1 = Float.valueOf(0.0f);
            DEFAULT_X = r1;
            DEFAULT_Y = r1;
            DEFAULT_WIDTH = r1;
            DEFAULT_HEIGHT = r1;
            DEFAULT_CORNERRADIUS = r1;
        }

        public RectArgs(Float r8, Float r9, Float r10, Float r11, Float r12) {
            this(r8, r9, r10, r11, r12, ByteString.EMPTY);
        }

        public RectArgs(Float r2, Float r3, Float r4, Float r5, Float r6, ByteString r7) {
            super(ADAPTER, r7);
            this.x = r2;
            this.y = r3;
            this.width = r4;
            this.height = r5;
            this.cornerRadius = r6;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof RectArgs) == true) goto L8;
            return false;
        L8:
            RectArgs r6 = (RectArgs) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L21:
            return false;
        L11:
            if (Internal.equals(this.x, r6.x) == false) goto L21;
            if (Internal.equals(this.y, r6.y) == false) goto L21;
            if (Internal.equals(this.width, r6.width) == false) goto L21;
            if (Internal.equals(this.height, r6.height) == false) goto L21;
            if (Internal.equals(this.cornerRadius, r6.cornerRadius) == false) goto L21;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L25;
            int r1 = unknownFields().hashCode() * 37;
            Float r2 = this.x;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            Float r6 = this.y;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            Float r9 = this.width;
            if (r9 == null) goto L15;
            int r10 = r9.hashCode();
        L16:
            int r11 = (r8 + r10) * 37;
            Float r12 = this.height;
            if (r12 == null) goto L19;
            int r13 = r12.hashCode();
        L20:
            int r14 = (r11 + r13) * 37;
            Float r15 = this.cornerRadius;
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
        public Builder newBuilder() {
            Builder r0 = new Builder();
            r0.x = this.x.floatValue();
            r0.y = this.y.floatValue();
            r0.width = this.width.floatValue();
            r0.height = this.height.floatValue();
            r0.cornerRadius = this.cornerRadius.floatValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }

        @Override // com.squareup.wire.Message
        public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
            return newBuilder();
        }
    }

    public static final class ShapeArgs extends AndroidMessage<ShapeArgs, Builder> {
        public static final ProtoAdapter<ShapeArgs> ADAPTER = null;
        public static final Parcelable.Creator<ShapeArgs> CREATOR = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", returnDefaultValue = false, tag = 1)
        public final String d;

        public static final class Builder extends Message.Builder<ShapeArgs, Builder> {
            public String d;

            public Builder() {
            }

            @Override // com.squareup.wire.Message.Builder
            public ShapeArgs build() {
                return new ShapeArgs(this.d, super.buildUnknownFields());
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            public Builder d(String r1) {
                this.d = r1;
                return this;
            }
        }

        static {
            ProtoAdapter<ShapeArgs> r0 = ProtoAdapter.newMessageAdapter(ShapeArgs.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
        }

        public ShapeArgs(String r2) {
            this(r2, ByteString.EMPTY);
        }

        public ShapeArgs(String r2, ByteString r3) {
            super(ADAPTER, r3);
            this.d = r2;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof ShapeArgs) == true) goto L8;
            return false;
        L8:
            ShapeArgs r6 = (ShapeArgs) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L13:
            return false;
        L11:
            if (Internal.equals(this.d, r6.d) == false) goto L13;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L10;
            int r1 = unknownFields().hashCode() * 37;
            String r2 = this.d;
            if (r2 == null) goto L7;
            int r3 = r2.hashCode();
        L8:
            int r4 = r1 + r3;
            this.hashCode = r4;
            return r4;
        L7:
            r3 = 0;
            goto L8
        L10:
            return r0;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder r0 = new Builder();
            r0.d = this.d;
            r0.addUnknownFields(unknownFields());
            return r0;
        }

        @Override // com.squareup.wire.Message
        public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
            return newBuilder();
        }
    }

    public static final class ShapeStyle extends AndroidMessage<ShapeStyle, Builder> {
        public static final ProtoAdapter<ShapeStyle> ADAPTER = null;
        public static final Parcelable.Creator<ShapeStyle> CREATOR = null;
        public static final LineCap DEFAULT_LINECAP = null;
        public static final Float DEFAULT_LINEDASHI = null;
        public static final Float DEFAULT_LINEDASHII = null;
        public static final Float DEFAULT_LINEDASHIII = null;
        public static final LineJoin DEFAULT_LINEJOIN = null;
        public static final Float DEFAULT_MITERLIMIT = null;
        public static final Float DEFAULT_STROKEWIDTH = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;
        private int _lineCap_value;
        private int _lineJoin_value;

        @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor#ADAPTER", returnDefaultValue = false, tag = 1)
        public final RGBAColor fill;

        @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineCap#ADAPTER", returnDefaultValue = false, tag = 4)
        public final LineCap lineCap;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 7)
        public final Float lineDashI;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 8)
        public final Float lineDashII;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 9)
        public final Float lineDashIII;

        @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$LineJoin#ADAPTER", returnDefaultValue = false, tag = 5)
        public final LineJoin lineJoin;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 6)
        public final Float miterLimit;

        @WireField(adapter = "com.opensource.svgaplayer.proto.ShapeEntity$ShapeStyle$RGBAColor#ADAPTER", returnDefaultValue = false, tag = 2)
        public final RGBAColor stroke;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 3)
        public final Float strokeWidth;

        public static final class Builder extends Message.Builder<ShapeStyle, Builder> {
            private int _lineCap_value;
            private int _lineJoin_value;
            public RGBAColor fill;
            public LineCap lineCap;
            public float lineDashI;
            public float lineDashII;
            public float lineDashIII;
            public LineJoin lineJoin;
            public float miterLimit;
            public RGBAColor stroke;
            public float strokeWidth;

            public Builder() {
            }

            static /* synthetic */ int access$102(Builder r0, int r1) {
                r0._lineCap_value = r1;
                return r1;
            }

            static /* synthetic */ int access$202(Builder r0, int r1) {
                r0._lineJoin_value = r1;
                return r1;
            }

            @Override // com.squareup.wire.Message.Builder
            public ShapeStyle build() {
                return new ShapeStyle(this.fill, this.stroke, Float.valueOf(this.strokeWidth), this.lineCap, this._lineCap_value, this.lineJoin, this._lineJoin_value, Float.valueOf(this.miterLimit), Float.valueOf(this.lineDashI), Float.valueOf(this.lineDashII), Float.valueOf(this.lineDashIII), super.buildUnknownFields());
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            public Builder fill(RGBAColor r1) {
                this.fill = r1;
                return this;
            }

            public Builder lineCap(LineCap r1) {
                this.lineCap = r1;
                return this;
            }

            public Builder lineDashI(Float r1) {
                this.lineDashI = r1.floatValue();
                return this;
            }

            public Builder lineDashII(Float r1) {
                this.lineDashII = r1.floatValue();
                return this;
            }

            public Builder lineDashIII(Float r1) {
                this.lineDashIII = r1.floatValue();
                return this;
            }

            public Builder lineJoin(LineJoin r1) {
                this.lineJoin = r1;
                return this;
            }

            public Builder miterLimit(Float r1) {
                this.miterLimit = r1.floatValue();
                return this;
            }

            public Builder stroke(RGBAColor r1) {
                this.stroke = r1;
                return this;
            }

            public Builder strokeWidth(Float r1) {
                this.strokeWidth = r1.floatValue();
                return this;
            }
        }

        public static final enum LineCap extends Enum<LineCap> implements WireEnum {
            private static final /* synthetic */ LineCap[] $VALUES = null;
            public static final ProtoAdapter<LineCap> ADAPTER = null;
            public static final LineCap LineCap_BUTT = null;
            public static final LineCap LineCap_ROUND = null;
            public static final LineCap LineCap_SQUARE = null;
            public static final LineCap UNRECOGNIZED = null;
            private final int value;

            static {
                LineCap r0 = new LineCap("LineCap_BUTT", 0, 0);
                LineCap_BUTT = r0;
                LineCap r1 = new LineCap("LineCap_ROUND", 1, 1);
                LineCap_ROUND = r1;
                LineCap r3 = new LineCap("LineCap_SQUARE", 2, 2);
                LineCap_SQUARE = r3;
                LineCap r5 = new LineCap("UNRECOGNIZED", 3, -1);
                UNRECOGNIZED = r5;
                $VALUES = new LineCap[]{r0, r1, r3, r5};
                ADAPTER = ProtoAdapter.newEnumAdapter(LineCap.class);
            }

            private LineCap(String r1, int r2, int r3) {
                super(r1, r2);
                this.value = r3;
            }

            public static LineCap fromValue(int r1) {
                if (r1 == 0) goto L14;
                if (r1 == 1) goto L12;
                if (r1 == 2) goto L10;
                return UNRECOGNIZED;
            L10:
                return LineCap_SQUARE;
            L12:
                return LineCap_ROUND;
            L14:
                return LineCap_BUTT;
            }

            public static LineCap valueOf(String r1) {
                return (LineCap) Enum.valueOf(LineCap.class, r1);
            }

            public static LineCap[] values() {
                return (LineCap[]) $VALUES.clone();
            }

            @Override // com.squareup.wire.WireEnum
            public int getValue() {
                return this.value;
            }
        }

        public static final enum LineJoin extends Enum<LineJoin> implements WireEnum {
            private static final /* synthetic */ LineJoin[] $VALUES = null;
            public static final ProtoAdapter<LineJoin> ADAPTER = null;
            public static final LineJoin LineJoin_BEVEL = null;
            public static final LineJoin LineJoin_MITER = null;
            public static final LineJoin LineJoin_ROUND = null;
            public static final LineJoin UNRECOGNIZED = null;
            private final int value;

            static {
                LineJoin r0 = new LineJoin("LineJoin_MITER", 0, 0);
                LineJoin_MITER = r0;
                LineJoin r1 = new LineJoin("LineJoin_ROUND", 1, 1);
                LineJoin_ROUND = r1;
                LineJoin r3 = new LineJoin("LineJoin_BEVEL", 2, 2);
                LineJoin_BEVEL = r3;
                LineJoin r5 = new LineJoin("UNRECOGNIZED", 3, -1);
                UNRECOGNIZED = r5;
                $VALUES = new LineJoin[]{r0, r1, r3, r5};
                ADAPTER = ProtoAdapter.newEnumAdapter(LineJoin.class);
            }

            private LineJoin(String r1, int r2, int r3) {
                super(r1, r2);
                this.value = r3;
            }

            public static LineJoin fromValue(int r1) {
                if (r1 == 0) goto L14;
                if (r1 == 1) goto L12;
                if (r1 == 2) goto L10;
                return UNRECOGNIZED;
            L10:
                return LineJoin_BEVEL;
            L12:
                return LineJoin_ROUND;
            L14:
                return LineJoin_MITER;
            }

            public static LineJoin valueOf(String r1) {
                return (LineJoin) Enum.valueOf(LineJoin.class, r1);
            }

            public static LineJoin[] values() {
                return (LineJoin[]) $VALUES.clone();
            }

            @Override // com.squareup.wire.WireEnum
            public int getValue() {
                return this.value;
            }
        }

        public static final class RGBAColor extends AndroidMessage<RGBAColor, Builder> {
            public static final ProtoAdapter<RGBAColor> ADAPTER = null;
            public static final Parcelable.Creator<RGBAColor> CREATOR = null;
            public static final Float DEFAULT_A = null;
            public static final Float DEFAULT_B = null;
            public static final Float DEFAULT_G = null;
            public static final Float DEFAULT_R = null;
            private static final long serialVersionUID = 0;
            private boolean __isDefaultInstance;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 4)
            public final Float a;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 3)
            public final Float b;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 2)
            public final Float g;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", returnDefaultValue = false, tag = 1)
            public final Float r;

            public static final class Builder extends Message.Builder<RGBAColor, Builder> {
                public float a;
                public float b;
                public float g;
                public float r;

                public Builder() {
                }

                public Builder a(Float r1) {
                    this.a = r1.floatValue();
                    return this;
                }

                public Builder b(Float r1) {
                    this.b = r1.floatValue();
                    return this;
                }

                @Override // com.squareup.wire.Message.Builder
                public RGBAColor build() {
                    return new RGBAColor(Float.valueOf(this.r), Float.valueOf(this.g), Float.valueOf(this.b), Float.valueOf(this.a), super.buildUnknownFields());
                }

                @Override // com.squareup.wire.Message.Builder
                public /* bridge */ /* synthetic */ Message build() {
                    return build();
                }

                public Builder g(Float r1) {
                    this.g = r1.floatValue();
                    return this;
                }

                public Builder r(Float r1) {
                    this.r = r1.floatValue();
                    return this;
                }
            }

            static {
                ProtoAdapter<RGBAColor> r0 = ProtoAdapter.newMessageAdapter(RGBAColor.class);
                ADAPTER = r0;
                CREATOR = AndroidMessage.newCreator(r0);
                Float r1 = Float.valueOf(0.0f);
                DEFAULT_R = r1;
                DEFAULT_G = r1;
                DEFAULT_B = r1;
                DEFAULT_A = r1;
            }

            public RGBAColor(Float r7, Float r8, Float r9, Float r10) {
                this(r7, r8, r9, r10, ByteString.EMPTY);
            }

            public RGBAColor(Float r2, Float r3, Float r4, Float r5, ByteString r6) {
                super(ADAPTER, r6);
                this.r = r2;
                this.g = r3;
                this.b = r4;
                this.a = r5;
            }

            public final boolean __isDefaultInstance() {
                return this.__isDefaultInstance;
            }

            public boolean equals(Object r5) {
                if (r5 != this) goto L6;
                return true;
            L6:
                if ((r5 instanceof RGBAColor) == true) goto L8;
                return false;
            L8:
                RGBAColor r6 = (RGBAColor) r5;
                if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
            L19:
                return false;
            L11:
                if (Internal.equals(this.r, r6.r) == false) goto L19;
                if (Internal.equals(this.g, r6.g) == false) goto L19;
                if (Internal.equals(this.b, r6.b) == false) goto L19;
                if (Internal.equals(this.a, r6.a) == false) goto L19;
                return true;
            }

            public int hashCode() {
                int r0 = this.hashCode;
                if (r0 != 0) goto L21;
                int r1 = unknownFields().hashCode() * 37;
                Float r2 = this.r;
                int r3 = 0;
                if (r2 == null) goto L7;
                int r4 = r2.hashCode();
            L8:
                int r5 = (r1 + r4) * 37;
                Float r6 = this.g;
                if (r6 == null) goto L11;
                int r7 = r6.hashCode();
            L12:
                int r8 = (r5 + r7) * 37;
                Float r9 = this.b;
                if (r9 == null) goto L15;
                int r10 = r9.hashCode();
            L16:
                int r11 = (r8 + r10) * 37;
                Float r12 = this.a;
                if (r12 == null) goto L19;
                r3 = r12.hashCode();
            L19:
                int r13 = r11 + r3;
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
            public Builder newBuilder() {
                Builder r0 = new Builder();
                r0.r = this.r.floatValue();
                r0.g = this.g.floatValue();
                r0.b = this.b.floatValue();
                r0.a = this.a.floatValue();
                r0.addUnknownFields(unknownFields());
                return r0;
            }

            @Override // com.squareup.wire.Message
            public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
                return newBuilder();
            }
        }

        static {
            ProtoAdapter<ShapeStyle> r0 = ProtoAdapter.newMessageAdapter(ShapeStyle.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            Float r1 = Float.valueOf(0.0f);
            DEFAULT_STROKEWIDTH = r1;
            DEFAULT_LINECAP = LineCap.LineCap_BUTT;
            DEFAULT_LINEJOIN = LineJoin.LineJoin_MITER;
            DEFAULT_MITERLIMIT = r1;
            DEFAULT_LINEDASHI = r1;
            DEFAULT_LINEDASHII = r1;
            DEFAULT_LINEDASHIII = r1;
        }

        public ShapeStyle(RGBAColor r14, RGBAColor r15, Float r16, LineCap r17, int r18, LineJoin r19, int r20, Float r21, Float r22, Float r23, Float r24) {
            this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
        }

        public ShapeStyle(RGBAColor r2, RGBAColor r3, Float r4, LineCap r5, int r6, LineJoin r7, int r8, Float r9, Float r10, Float r11, Float r12, ByteString r13) {
            super(ADAPTER, r13);
            this._lineCap_value = DEFAULT_LINECAP.getValue();
            DEFAULT_LINEJOIN.getValue();
            this.fill = r2;
            this.stroke = r3;
            this.strokeWidth = r4;
            this.lineCap = r5;
            this._lineCap_value = r6;
            this.lineJoin = r7;
            this._lineJoin_value = r8;
            this.miterLimit = r9;
            this.lineDashI = r10;
            this.lineDashII = r11;
            this.lineDashIII = r12;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof ShapeStyle) == true) goto L8;
            return false;
        L8:
            ShapeStyle r6 = (ShapeStyle) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L33:
            return false;
        L11:
            if (Internal.equals(this.fill, r6.fill) == false) goto L33;
            if (Internal.equals(this.stroke, r6.stroke) == false) goto L33;
            if (Internal.equals(this.strokeWidth, r6.strokeWidth) == false) goto L33;
            if (Internal.equals(this.lineCap, r6.lineCap) == false) goto L33;
            if (Internal.equals(Integer.valueOf(this._lineCap_value), Integer.valueOf(r6._lineCap_value)) == false) goto L33;
            if (Internal.equals(this.lineJoin, r6.lineJoin) == false) goto L33;
            if (Internal.equals(Integer.valueOf(this._lineJoin_value), Integer.valueOf(r6._lineJoin_value)) == false) goto L33;
            if (Internal.equals(this.miterLimit, r6.miterLimit) == false) goto L33;
            if (Internal.equals(this.lineDashI, r6.lineDashI) == false) goto L33;
            if (Internal.equals(this.lineDashII, r6.lineDashII) == false) goto L33;
            if (Internal.equals(this.lineDashIII, r6.lineDashIII) == false) goto L33;
            return true;
        }

        public final int getLineCapValue() {
            return this._lineCap_value;
        }

        public final int getLineJoinValue() {
            return this._lineJoin_value;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L41;
            int r1 = unknownFields().hashCode() * 37;
            RGBAColor r2 = this.fill;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            RGBAColor r6 = this.stroke;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            Float r9 = this.strokeWidth;
            if (r9 == null) goto L15;
            int r10 = r9.hashCode();
        L16:
            int r11 = (r8 + r10) * 37;
            LineCap r12 = this.lineCap;
            if (r12 == null) goto L19;
            int r13 = r12.hashCode();
        L20:
            int r14 = (((r11 + r13) * 37) + this._lineCap_value) * 37;
            LineJoin r15 = this.lineJoin;
            if (r15 == null) goto L23;
            int r16 = r15.hashCode();
        L24:
            int r17 = (((r14 + r16) * 37) + this._lineJoin_value) * 37;
            Float r18 = this.miterLimit;
            if (r18 == null) goto L27;
            int r19 = r18.hashCode();
        L28:
            int r20 = (r17 + r19) * 37;
            Float r21 = this.lineDashI;
            if (r21 == null) goto L31;
            int r22 = r21.hashCode();
        L32:
            int r23 = (r20 + r22) * 37;
            Float r24 = this.lineDashII;
            if (r24 == null) goto L35;
            int r25 = r24.hashCode();
        L36:
            int r26 = (r23 + r25) * 37;
            Float r27 = this.lineDashIII;
            if (r27 == null) goto L39;
            r3 = r27.hashCode();
        L39:
            int r28 = r26 + r3;
            this.hashCode = r28;
            return r28;
        L35:
            r25 = 0;
            goto L36
        L31:
            r22 = 0;
            goto L32
        L27:
            r19 = 0;
            goto L28
        L23:
            r16 = 0;
            goto L24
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
        L41:
            return r0;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder r0 = new Builder();
            r0.fill = this.fill;
            r0.stroke = this.stroke;
            r0.strokeWidth = this.strokeWidth.floatValue();
            r0.lineCap = this.lineCap;
            Builder.access$102(r0, this._lineCap_value);
            r0.lineJoin = this.lineJoin;
            Builder.access$202(r0, this._lineJoin_value);
            r0.miterLimit = this.miterLimit.floatValue();
            r0.lineDashI = this.lineDashI.floatValue();
            r0.lineDashII = this.lineDashII.floatValue();
            r0.lineDashIII = this.lineDashIII.floatValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }

        @Override // com.squareup.wire.Message
        public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
            return newBuilder();
        }
    }

    public static final enum ShapeType extends Enum<ShapeType> implements WireEnum {
        private static final /* synthetic */ ShapeType[] $VALUES = null;
        public static final ProtoAdapter<ShapeType> ADAPTER = null;
        public static final ShapeType ELLIPSE = null;
        public static final ShapeType KEEP = null;
        public static final ShapeType RECT = null;
        public static final ShapeType SHAPE = null;
        public static final ShapeType UNRECOGNIZED = null;
        private final int value;

        static {
            ShapeType r0 = new ShapeType("SHAPE", 0, 0);
            SHAPE = r0;
            ShapeType r1 = new ShapeType("RECT", 1, 1);
            RECT = r1;
            ShapeType r3 = new ShapeType("ELLIPSE", 2, 2);
            ELLIPSE = r3;
            ShapeType r5 = new ShapeType("KEEP", 3, 3);
            KEEP = r5;
            ShapeType r7 = new ShapeType("UNRECOGNIZED", 4, -1);
            UNRECOGNIZED = r7;
            $VALUES = new ShapeType[]{r0, r1, r3, r5, r7};
            ADAPTER = ProtoAdapter.newEnumAdapter(ShapeType.class);
        }

        private ShapeType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static ShapeType fromValue(int r1) {
            if (r1 == 0) goto L18;
            if (r1 == 1) goto L16;
            if (r1 == 2) goto L14;
            if (r1 == 3) goto L12;
            return UNRECOGNIZED;
        L12:
            return KEEP;
        L14:
            return ELLIPSE;
        L16:
            return RECT;
        L18:
            return SHAPE;
        }

        public static ShapeType valueOf(String r1) {
            return (ShapeType) Enum.valueOf(ShapeType.class, r1);
        }

        public static ShapeType[] values() {
            return (ShapeType[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ProtoAdapter<ShapeEntity> r0 = ProtoAdapter.newMessageAdapter(ShapeEntity.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = ShapeType.SHAPE;
    }

    public ShapeEntity(ShapeType r10, int r11, ShapeStyle r12, Transform r13, ShapeArgs r14, RectArgs r15, EllipseArgs r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public ShapeEntity(ShapeType r2, int r3, ShapeStyle r4, Transform r5, ShapeArgs r6, RectArgs r7, EllipseArgs r8, ByteString r9) {
        super(ADAPTER, r9);
        this._type_value = DEFAULT_TYPE.getValue();
        if (Internal.countNonNull(r6, r7, r8) > 1) goto L7;
        this.type = r2;
        this._type_value = r3;
        this.styles = r4;
        this.transform = r5;
        this.shape = r6;
        this.rect = r7;
        this.ellipse = r8;
        return;
    L7:
        throw new IllegalArgumentException("at most one of shape, rect, ellipse may be non-null");
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ShapeEntity) == true) goto L8;
        return false;
    L8:
        ShapeEntity r6 = (ShapeEntity) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L25;
        if (Internal.equals(this.styles, r6.styles) == false) goto L25;
        if (Internal.equals(this.transform, r6.transform) == false) goto L25;
        if (Internal.equals(this.shape, r6.shape) == false) goto L25;
        if (Internal.equals(this.rect, r6.rect) == false) goto L25;
        if (Internal.equals(this.ellipse, r6.ellipse) == false) goto L25;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        ShapeType r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._type_value) * 37;
        ShapeStyle r6 = this.styles;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Transform r9 = this.transform;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ShapeArgs r12 = this.shape;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        RectArgs r15 = this.rect;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        EllipseArgs r18 = this.ellipse;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.styles = this.styles;
        r0.transform = this.transform;
        r0.shape = this.shape;
        r0.rect = this.rect;
        r0.ellipse = this.ellipse;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
