package com.fiveup.dominocounter.help;

/**
 * Created by GOETT on 06/10/2017.
 */
import android.content.Context;
import android.util.AttributeSet;

/* Based on
 * from http://stackoverflow.com/questions/2617266/how-to-adjust-text-font-size-to-fit-textview
 */
public class AutoResizeTextView extends android.support.v7.widget.AppCompatTextView {

    private final int mOriginalTextSize;
    private final int mMinTextSize;
    private final static int sMinSize = 20;

    public AutoResizeTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        mOriginalTextSize = (int) getTextSize();
        mMinTextSize = (int) sMinSize;
    }

    @Override
    protected void onTextChanged(CharSequence text, int start, int lengthBefore, int lengthAfter) {
        super.onTextChanged(text, start, lengthBefore, lengthAfter);
        ViewUtil.resizeText(this, mOriginalTextSize, mMinTextSize);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        ViewUtil.resizeText(this, mOriginalTextSize, mMinTextSize);
    }

}