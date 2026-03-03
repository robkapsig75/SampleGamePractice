package crc644965c3453d791bcd;


public class ScaleListener
	extends android.view.ScaleGestureDetector.SimpleOnScaleGestureListener
	implements
		mono.android.IGCUserPeer
{
/** @hide */
	public static final String __md_methods;
	static {
		__md_methods = 
			"n_onScaleBegin:(Landroid/view/ScaleGestureDetector;)Z:GetOnScaleBegin_Landroid_view_ScaleGestureDetector_Handler\n" +
			"n_onScaleEnd:(Landroid/view/ScaleGestureDetector;)V:GetOnScaleEnd_Landroid_view_ScaleGestureDetector_Handler\n" +
			"n_onScale:(Landroid/view/ScaleGestureDetector;)Z:GetOnScale_Landroid_view_ScaleGestureDetector_Handler\n" +
			"";
		mono.android.Runtime.register ("AppoMobi.Maui.Gestures.ScaleListener, AppoMobi.Maui.Gestures", ScaleListener.class, __md_methods);
	}


	public ScaleListener ()
	{
		super ();
		if (getClass () == ScaleListener.class) {
			mono.android.TypeManager.Activate ("AppoMobi.Maui.Gestures.ScaleListener, AppoMobi.Maui.Gestures", "", this, new java.lang.Object[] {  });
		}
	}

	public ScaleListener (android.content.Context p0, crc644965c3453d791bcd.PlatformTouchEffect_TouchListener p1)
	{
		super ();
		if (getClass () == ScaleListener.class) {
			mono.android.TypeManager.Activate ("AppoMobi.Maui.Gestures.ScaleListener, AppoMobi.Maui.Gestures", "Android.Content.Context, Mono.Android:AppoMobi.Maui.Gestures.PlatformTouchEffect+TouchListener, AppoMobi.Maui.Gestures", this, new java.lang.Object[] { p0, p1 });
		}
	}


	public boolean onScaleBegin (android.view.ScaleGestureDetector p0)
	{
		return n_onScaleBegin (p0);
	}

	private native boolean n_onScaleBegin (android.view.ScaleGestureDetector p0);


	public void onScaleEnd (android.view.ScaleGestureDetector p0)
	{
		n_onScaleEnd (p0);
	}

	private native void n_onScaleEnd (android.view.ScaleGestureDetector p0);


	public boolean onScale (android.view.ScaleGestureDetector p0)
	{
		return n_onScale (p0);
	}

	private native boolean n_onScale (android.view.ScaleGestureDetector p0);

	private java.util.ArrayList refList;
	public void monodroidAddReference (java.lang.Object obj)
	{
		if (refList == null)
			refList = new java.util.ArrayList ();
		refList.add (obj);
	}

	public void monodroidClearReferences ()
	{
		if (refList != null)
			refList.clear ();
	}
}
