<?php
if ($_SERVER["REQUEST_METHOD"] == "POST") {
    // Collect form data
    $name = $_POST['name'];
    $phone = $_POST['phone'];
    $email = $_POST['email'] ?? '';
    $address = $_POST['address'];
    $start_date = $_POST['start-date'];
    $duration = $_POST['duration'];
    $end_date = $_POST['end-date'] ?? '';
    
    // Calculate end date if not custom
    if ($duration != 'custom') {
        $end_date = date('Y-m-d', strtotime($start_date . " + $duration days"));
    }
    
    // Process payment (this would be replaced with actual payment gateway integration)
    // Save to database (this would be replaced with actual database code)
    
    // Send confirmation email
    $to = $email;
    $subject = "AGRI TECH - Equipment Booking Confirmation";
    $message = "Dear $name,\n\n";
    $message .= "Thank you for booking with AGRI TECH.\n\n";
    $message .= "Booking Details:\n";
    $message .= "Equipment: Mahindra 575 DI Tractor\n";
    $message .= "Start Date: $start_date\n";
    $message .= "End Date: $end_date\n";
    $message .= "Delivery Address: $address\n\n";
    $message .= "Our representative will contact you shortly to confirm the delivery.\n\n";
    $message .= "Regards,\nAGRI TECH Team";
    
    $headers = "From: bookings@agritech.com";
    
    if (mail($to, $subject, $message, $headers)) {
        header("Location: booking-success.html");
    } else {
        header("Location: booking-error.html");
    }
}
?>